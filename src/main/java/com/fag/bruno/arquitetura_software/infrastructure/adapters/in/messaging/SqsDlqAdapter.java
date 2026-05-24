package com.fag.bruno.arquitetura_software.infrastructure.adapters.in.messaging;

import com.fag.bruno.arquitetura_software.application.ports.in.service.AuditoriaServicePort;
import com.fag.bruno.arquitetura_software.infrastructure.adapters.in.messaging.dto.MensagemDlqDTO;
import io.awspring.cloud.sqs.annotation.SqsListener;
import org.springframework.messaging.handler.annotation.Headers;
import org.springframework.messaging.handler.annotation.Payload;

import java.util.Map;

import org.springframework.stereotype.Component;

@Component
public class SqsDlqAdapter {

    private final AuditoriaServicePort auditoriaServicePort;

    public SqsDlqAdapter(AuditoriaServicePort auditoriaServicePort) {
        this.auditoriaServicePort = auditoriaServicePort;
    }

    @SqsListener("${queue.dlq-events}")
    public void receberMensagem(@Payload MensagemDlqDTO dto, String payloadBruto, @Headers Map<String, Object> headers) {
        String motivoErro = "Erro redirecionado por politica de DLQ";

        if (headers != null) {
            if (headers.containsKey("x-dead-letter-exception-message")) {
                motivoErro = String.valueOf(headers.get("x-dead-letter-exception-message"));
            } else if (headers.containsKey("sqs_exception_message")) {
                motivoErro = String.valueOf(headers.get("sqs_exception_message"));
            }
        }

        System.out.println("Mensagem recebida da DLQ para o cliente: " + dto.getCustomerId());
        auditoriaServicePort.processarMensagemDlq(dto, payloadBruto, motivoErro);
        System.out.println("Mensagem de erro auditada e salva no banco com sucesso.");
    }
}