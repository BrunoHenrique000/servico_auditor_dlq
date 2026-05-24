package com.fag.bruno.arquitetura_software.infrastructure.adapters.out.persistence.h2.repository;

import com.fag.bruno.arquitetura_software.application.ports.out.persistence.AuditoriaRepositoryPort;
import com.fag.bruno.arquitetura_software.core.domain.bo.EventoAuditoriaBO;
import com.fag.bruno.arquitetura_software.infrastructure.adapters.out.persistence.h2.entity.EventoAuditoriaEntity;
import com.fag.bruno.arquitetura_software.infrastructure.adapters.out.persistence.h2.jpa.SpringJpaAuditoriaRepository;
import com.fag.bruno.arquitetura_software.infrastructure.adapters.out.persistence.h2.mapper.EventoAuditoriaMapper;
import org.springframework.stereotype.Component;

@Component
public class AuditoriaRepositoryAdapter implements AuditoriaRepositoryPort {

    private final SpringJpaAuditoriaRepository jpaRepository;

    public AuditoriaRepositoryAdapter(SpringJpaAuditoriaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public EventoAuditoriaBO salvar(EventoAuditoriaBO evento) {
        EventoAuditoriaEntity entity = EventoAuditoriaMapper.toEntity(evento);
        EventoAuditoriaEntity entitySalva = jpaRepository.save(entity);
        return EventoAuditoriaMapper.toDomain(entitySalva);
    }
}