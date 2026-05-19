package com.example.servico_auditor_dlq.infrastructure.adapter.out;

import org.springframework.data.jpa.repository.JpaRepository;

public interface AuditErrorJpaRepository extends JpaRepository<AuditErrorEntity, String> {
}