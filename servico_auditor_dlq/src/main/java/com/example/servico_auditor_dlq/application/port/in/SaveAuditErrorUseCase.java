package com.example.servico_auditor_dlq.application.port.in;

import com.example.servico_auditor_dlq.infrastructure.dto.OrderEventDTO;

public interface SaveAuditErrorUseCase {
    void execute(OrderEventDTO dto, String rawPayload);
}