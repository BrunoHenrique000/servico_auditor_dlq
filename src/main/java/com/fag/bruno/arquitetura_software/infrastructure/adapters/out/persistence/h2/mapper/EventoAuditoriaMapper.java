package com.fag.bruno.arquitetura_software.infrastructure.adapters.out.persistence.h2.mapper;

import com.fag.bruno.arquitetura_software.core.domain.bo.EventoAuditoriaBO;
import com.fag.bruno.arquitetura_software.infrastructure.adapters.out.persistence.h2.entity.EventoAuditoriaEntity;

public class EventoAuditoriaMapper {

    public static EventoAuditoriaEntity toEntity(EventoAuditoriaBO bo) {
        if (bo == null) {
            return null;
        }
        return new EventoAuditoriaEntity(
                bo.getErrorId(),
                bo.getQueueName(),
                bo.getPayload(),
                bo.getTimestamp(),
                bo.getStatus(),
                bo.getSeverity()
        );
    }

    public static EventoAuditoriaBO toDomain(EventoAuditoriaEntity entity) {
        if (entity == null) {
            return null;
        }
        return new EventoAuditoriaBO(
                entity.getErrorId(),
                entity.getQueueName(),
                entity.getPayload(),
                entity.getTimestamp(),
                entity.getStatus(),
                entity.getSeverity()
        );
    }
}