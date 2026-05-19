package com.example.servico_auditor_dlq.infrastructure.dto;

import lombok.Data;

import java.time.Instant;
import java.util.List;

@Data
public class OrderEventDTO {

    private String zipCode;
    private Long customerId;
    private List<OrderItemDTO> orderItems;
    private String origin;
    private Instant occurredAt;
}