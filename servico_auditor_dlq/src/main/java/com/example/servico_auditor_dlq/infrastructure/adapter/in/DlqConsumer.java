package com.example.servico_auditor_dlq.infrastructure.adapter.in;

import com.example.servico_auditor_dlq.application.port.in.SaveAuditErrorUseCase;
import com.example.servico_auditor_dlq.infrastructure.dto.OrderEventDTO;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.awspring.cloud.sqs.annotation.SqsListener;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class DlqConsumer {

    private final SaveAuditErrorUseCase saveAuditErrorUseCase;
    private final ObjectMapper objectMapper;

    @SqsListener("${queue.dlq-name}")
    public void consume(String payload) {
        try {
            log.info("Mensagem recebida da DLQ: {}", payload);

            OrderEventDTO dto = objectMapper.readValue(payload, OrderEventDTO.class);
            saveAuditErrorUseCase.execute(dto, payload);

            log.info("Mensagem salva com sucesso no banco de auditoria");
        } catch (Exception ex) {
            log.error("Erro ao processar mensagem da DLQ", ex);
            throw new RuntimeException(ex);
        }
    }
}