package com.example.servico_auditor_dlq.infrastructure.dto;

import lombok.Data;

@Data
public class OrderItemDTO {

    private Integer sku;
    private Integer amount;
}