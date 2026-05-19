package com.example.servico_auditor_dlq.application.port.out;

import com.example.servico_auditor_dlq.domain.model.AuditError;

public interface AuditErrorRepositoryPort {
    void save(AuditError auditError);
}