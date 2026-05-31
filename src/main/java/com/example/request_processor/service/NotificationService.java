package com.example.request_processor.service;

import com.example.request_processor.strategy.NotificationStrategyFactory;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class NotificationService {

    private final NotificationStrategyFactory strategyFactory;

    public void processNotification(String type, String message) {
        String messageId = UUID.randomUUID().toString();

        log.debug("Обработка уведомления. Type: {}, messageId: {}", type, messageId);

        var strategy = strategyFactory.getStrategy(type);
        strategy.processAndSave(message, messageId);
    }
}
