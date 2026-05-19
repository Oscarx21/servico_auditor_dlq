package com.example.servico_auditor_dlq.application.service;

import com.example.servico_auditor_dlq.application.port.in.SaveAuditErrorUseCase;
import com.example.servico_auditor_dlq.application.port.out.AuditErrorRepositoryPort;
import com.example.servico_auditor_dlq.domain.enums.Status;
import com.example.servico_auditor_dlq.domain.model.AuditError;
import com.example.servico_auditor_dlq.infrastructure.dto.OrderEventDTO;
import com.example.servico_auditor_dlq.infrastructure.util.SeverityCalculator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AuditService implements SaveAuditErrorUseCase {

    private final AuditErrorRepositoryPort repositoryPort;

    @Override
    public void execute(OrderEventDTO dto, String rawPayload) {

        AuditError auditError = new AuditError(
                UUID.randomUUID().toString(),
                dto.getOrigin(),
                rawPayload,
                Instant.now(),
                Status.PENDING_ANALYSIS,
                SeverityCalculator.calculate(dto)
        );

        repositoryPort.save(auditError);
    }
}