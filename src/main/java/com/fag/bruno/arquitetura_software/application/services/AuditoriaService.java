package com.fag.bruno.arquitetura_software.application.services;

import com.fag.bruno.arquitetura_software.application.ports.in.service.AuditoriaServicePort;
import com.fag.bruno.arquitetura_software.application.ports.out.persistence.AuditoriaRepositoryPort;
import com.fag.bruno.arquitetura_software.core.domain.bo.EventoAuditoriaBO;
import com.fag.bruno.arquitetura_software.infrastructure.adapters.in.messaging.dto.MensagemDlqDTO;
import com.fag.bruno.arquitetura_software.infrastructure.adapters.in.messaging.dto.OrderItemDTO;

public class AuditoriaService implements AuditoriaServicePort {

    private final AuditoriaRepositoryPort repositoryPort;

    public AuditoriaService(AuditoriaRepositoryPort repositoryPort) {
        this.repositoryPort = repositoryPort;
    }

    @Override
    public void processarMensagemDlq(MensagemDlqDTO dto, String payloadBruto, String motivoErro) {
        int quantidadeTotal = 0;

        if (dto != null && dto.getOrderItems() != null) {
            for (OrderItemDTO item : dto.getOrderItems()) {
                quantidadeTotal += item.getAmount();
            }
        }

        String payloadFinal = payloadBruto;
        if (motivoErro != null && !motivoErro.isEmpty()) {
            payloadFinal = "{\"error_reason\":\"" + motivoErro + "\",\"original_payload\":" + payloadBruto + "}";
        }

        EventoAuditoriaBO evento = EventoAuditoriaBO.criarNovaAuditoria(payloadFinal, quantidadeTotal);
        repositoryPort.salvar(evento);
    }
}