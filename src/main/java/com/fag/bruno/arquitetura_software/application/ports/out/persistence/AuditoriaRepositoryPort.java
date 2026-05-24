package com.fag.bruno.arquitetura_software.application.ports.out.persistence;

import com.fag.bruno.arquitetura_software.core.domain.bo.EventoAuditoriaBO;

public interface AuditoriaRepositoryPort {
    EventoAuditoriaBO salvar(EventoAuditoriaBO evento);
}