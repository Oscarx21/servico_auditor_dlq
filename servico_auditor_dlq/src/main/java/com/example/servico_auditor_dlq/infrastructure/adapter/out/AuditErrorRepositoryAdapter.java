package com.example.servico_auditor_dlq.infrastructure.adapter.out;

import com.example.servico_auditor_dlq.application.port.out.AuditErrorRepositoryPort;
import com.example.servico_auditor_dlq.domain.model.AuditError;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;

@Component
@RequiredArgsConstructor
public class AuditErrorRepositoryAdapter implements AuditErrorRepositoryPort {

    private final AuditErrorJpaRepository jpaRepository;

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter
            .ofPattern("yyyy-MM-dd HH:mm")
            .withZone(ZoneOffset.UTC);

    @Override
    public void save(AuditError auditError) {
        AuditErrorEntity entity = AuditErrorEntity.builder()
                .errorId(auditError.getErrorId())
                .queueName(auditError.getQueueName())
                .payload(auditError.getPayload())
                .timestamp(FORMATTER.format(auditError.getTimestamp())) // formatado aqui
                .status(auditError.getStatus())
                .severity(auditError.getSeverity())
                .build();

        jpaRepository.save(entity);
    }
}