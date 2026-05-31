package com.example.request_processor.scheduler;

import com.example.request_processor.model.NotificationOutbox;
import com.example.request_processor.repository.NotificationOutboxRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Component
@RequiredArgsConstructor
public class OutboxScheduler {

    private final NotificationOutboxRepository outboxRepository;
    private final KafkaTemplate<String, String> kafkaTemplate;

    @Value("${outbox.batch-size:50}")
    private int batchSize;

    @Scheduled(fixedDelayString = "${outbox.delay-ms:1000}")
    @Transactional
    public void processOutbox() {
        List<NotificationOutbox> messages = outboxRepository.findUnsentMessages();

        if(messages.isEmpty()) {
            log.debug("Не найдено неотправленных сообщений");
            return;
        }

        List<NotificationOutbox> toProcess = messages.stream()
                .limit(batchSize)
                .toList();

        log.info("Сообщения в процессе {}", toProcess.size());

        for (NotificationOutbox message : toProcess) {
            try {
                kafkaTemplate.send(message.getTopic(), message.getKey(), message.getValue())
                        .get();

                message.setSent(true);
                outboxRepository.save(message);

                log.info("Успешная отправка сообщения. topic: {}, key: {}",
                        message.getTopic(), message.getKey());
            } catch (Exception e) {
                message.setAttempt(message.getAttempt() + 1);
                outboxRepository.save(message);
                log.error("Не удалось отправить сообщение. topic: {}, key: {}, attempt: {}, error: {}",
                        message.getTopic(), message.getKey(), message.getAttempt(), e.getMessage());
            }
        }
    }
}
