package com.fag.bruno.arquitetura_software.core.domain.bo;

import com.fag.bruno.arquitetura_software.core.domain.exceptions.DomainException;

import java.time.LocalDateTime;
import java.util.UUID;

public class EventoAuditoriaBO {

    private String errorId;
    private String queueName;
    private String payload;
    private LocalDateTime timestamp;
    private String status;
    private String severity;

    public EventoAuditoriaBO(String errorId, String queueName, String payload, LocalDateTime timestamp, String status, String severity) {
        this.errorId = errorId;
        this.queueName = queueName;
        this.payload = payload;
        this.timestamp = timestamp;
        this.status = status;
        this.severity = severity;
    }

    public static EventoAuditoriaBO criarNovaAuditoria(String payload, int quantidadeTotalItens) {
        if (payload == null || payload.trim().isEmpty()) {
            throw new DomainException("O payload bruto da mensagem não pode ser nulo ou vazio.");
        }

        EventoAuditoriaBO novoEvento = new EventoAuditoriaBO(
                UUID.randomUUID().toString(),
                "T02N_BRUNO_HENRIQUE_DA_SILVA.fifo",
                payload,
                LocalDateTime.now(),
                "PENDING_ANALYSIS",
                definirSeveridade(quantidadeTotalItens)
        );

        return novoEvento;
    }

    private static String definirSeveridade(int quantidadeTotalItens) {
        if (quantidadeTotalItens < 0) {
            throw new DomainException("A quantidade total de itens não pode ser negativa: " + quantidadeTotalItens);
        }

        if (quantidadeTotalItens > 100) {
            return "HIGH";
        } else if (quantidadeTotalItens >= 50) {
            return "MEDIUM";
        } else {
            return "LOW";
        }
    }

    public String getErrorId() {
        return errorId;
    }

    public void setErrorId(String errorId) {
        this.errorId = errorId;
    }

    public String getQueueName() {
        return queueName;
    }

    public void setQueueName(String queueName) {
        this.queueName = queueName;
    }

    public String getPayload() {
        return payload;
    }

    public void setPayload(String payload) {
        this.payload = payload;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getSeverity() {
        return severity;
    }

    public void setSeverity(String severity) {
        this.severity = severity;
    }
}