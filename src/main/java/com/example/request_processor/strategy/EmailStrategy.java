package com.example.request_processor.strategy;

import com.example.request_processor.constant.Topic;
import com.example.request_processor.model.NotificationOutbox;
import com.example.request_processor.repository.NotificationOutboxRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.Map;
import java.util.UUID;

@Slf4j
@Component
@RequiredArgsConstructor
public class EmailStrategy implements NotificationStrategy{

    private final ObjectMapper objectMapper;
    private final NotificationOutboxRepository outboxRepository;

    @Override
    @Transactional
    public void processAndSave(String message, String messageId) {
        UUID key = UUID.randomUUID();
        String value = buildValue(message, messageId);

        NotificationOutbox outbox = NotificationOutbox.builder()
                .id(UUID.randomUUID())
                .topic(Topic.EMAIL_TOPIC)
                .key(key.toString())
                .value(value)
                .sent(false)
                .build();

        outboxRepository.save(outbox);

        log.info("Подготовлено сообщение для отправки. Key: {}, Payload: {}, topic: {}",
                key, value, Topic.EMAIL_TOPIC);
    }

    private String buildValue(String message, String messageId) {
        try {
            return objectMapper.writeValueAsString(
                    Map.of(
                            "messageId", messageId,
                            "subject", "Notification",
                            "content", message,
                            "recepient", "user@mail.ru",
                            "timestamp", System.currentTimeMillis()
                    )
            );
        } catch (Exception e) {
            throw new RuntimeException("Не удалось сформировать сообщение в Email", e);
        }
    }

    @Override
    public String getType() {
        return "EMAIL";
    }
}
