package com.example.servico_auditor_dlq.infrastructure.adapter.out;

import com.example.servico_auditor_dlq.domain.enums.Severity;
import com.example.servico_auditor_dlq.domain.enums.Status;
import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;

@Entity
@Table(name = "audit_errors")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AuditErrorEntity {

    @Id
    private String errorId;
    private String queueName;

    @Column(columnDefinition = "TEXT")
    private String payload;

    @Column
    private String timestamp;

    @Enumerated(EnumType.STRING)
    private Status status;

    @Enumerated(EnumType.STRING)
    private Severity severity;
}