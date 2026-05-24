# Serviço de Auditoria de Fila — DLQ (Dead Letter Queue)

Esse funciona como um "Hospital de Mensagens" independente. Desenvolvido
em Java 17 com Spring Boot 3.5.14 e Maven, ele consome os payloads que falharam e ficaram travados na nossa fila DLQ do
AWS SQS. A partir daí, o serviço faz uma triagem automática para medir a gravidade do erro (com base no volume de itens)
e salva tudo em um banco H2 local para podermos analisar o que deu errado com calma.

## Por que Arquitetura Hexagonal? (Ports & Adapters)

Para estruturar o projeto, decidi seguir o padrão Hexagonal. Como já tinha trabalhado com esse modelo antes, a lógica de
isolar o código fez sentido para esse cenário por três motivos principais:

1. A fila da AWS pode mudar, o negócio não. Então coração do sistema (`core.domain`) não sabe de onde a
   mensagem vem. Atualmente o gatilho é um listener do AWS SQS, mas se eventualmente a empresa resolver mudar para
   RabbitMQ ou Kafka,
   a nossa lógica de triagem continua idêntica. Só precisamos mexer no adaptador de entrada.
2. O banco de dados vira um detalhe, ou seja, estamos usando o banco H2 por praticidade. Se o volume de erros explodir
   e precisarmos migrar para outro banco de dados, a mudança fica restrita ao nosso adaptador de saída. O resto do
   sistema nem percebe.
3. Regras de negócio são puras e testáveis, visto que lógica que soma os itens e decide se o erro é `HIGH`, `MEDIUM` ou
   `LOW`
   está isolada no nosso Business Object (`EventoAuditoriaBO`). Essa classe foi escrita em Java puro, sem anotações
   Spring. O código ficou limpo, com boa leitura e facil para testes, já que não precisamos
   simular banco ou nuvem para validar a regra.