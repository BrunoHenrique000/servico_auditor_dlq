package com.fag.bruno.arquitetura_software.infrastructure.adapters.out.persistence.h2.jpa;

import com.fag.bruno.arquitetura_software.infrastructure.adapters.out.persistence.h2.entity.EventoAuditoriaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SpringJpaAuditoriaRepository extends JpaRepository<EventoAuditoriaEntity, String> {
}