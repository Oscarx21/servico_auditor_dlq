package com.example.servico_auditor_dlq.domain.model;

import com.example.servico_auditor_dlq.domain.enums.Severity;
import com.example.servico_auditor_dlq.domain.enums.Status;

import java.time.Instant;

public class AuditError {

    private String errorId;
    private String queueName;
    private String payload;
    private Instant timestamp;
    private Status status;
    private Severity severity;

    public AuditError(String errorId, String queueName, String payload,
                      Instant timestamp, Status status, Severity severity) {
        this.errorId = errorId;
        this.queueName = queueName;
        this.payload = payload;
        this.timestamp = timestamp;
        this.status = status;
        this.severity = severity;
    }

    // getters
    public String getErrorId() { return errorId; }
    public String getQueueName() { return queueName; }
    public String getPayload() { return payload; }
    public Instant getTimestamp() { return timestamp; }
    public Status getStatus() { return status; }
    public Severity getSeverity() { return severity; }
}