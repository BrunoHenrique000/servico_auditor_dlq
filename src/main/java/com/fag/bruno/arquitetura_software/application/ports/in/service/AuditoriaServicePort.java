package com.fag.bruno.arquitetura_software.application.ports.in.service;

import com.fag.bruno.arquitetura_software.infrastructure.adapters.in.messaging.dto.MensagemDlqDTO;

public interface AuditoriaServicePort {
    void processarMensagemDlq(MensagemDlqDTO dto, String payloadBruto, String motivoErro);
}