package com.example.servico_auditor_dlq.infrastructure.util;

import com.example.servico_auditor_dlq.infrastructure.dto.OrderEventDTO;
import com.example.servico_auditor_dlq.domain.enums.Severity;

public class SeverityCalculator {

    public static Severity calculate(OrderEventDTO dto) {

        int total = dto.getOrderItems()
                .stream()
                .mapToInt(item -> item.getAmount())
                .sum();

        if (total > 100) {
            return Severity.HIGH;
        }

        if (total >= 50) {
            return Severity.MEDIUM;
        }

        return Severity.LOW;
    }
}