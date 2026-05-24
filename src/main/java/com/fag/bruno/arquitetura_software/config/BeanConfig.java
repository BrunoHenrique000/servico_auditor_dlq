package com.fag.bruno.arquitetura_software.config;

import com.fag.bruno.arquitetura_software.application.ports.out.persistence.AuditoriaRepositoryPort;
import com.fag.bruno.arquitetura_software.application.services.AuditoriaService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfig {

    @Bean
    public AuditoriaService auditoriaService(AuditoriaRepositoryPort repositoryPort) {
        return new AuditoriaService(repositoryPort);
    }
}