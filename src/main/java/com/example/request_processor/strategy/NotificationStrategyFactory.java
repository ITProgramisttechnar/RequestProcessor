package com.example.request_processor.strategy;

import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class NotificationStrategyFactory {

    private final Map<String, NotificationStrategy> strategies = new ConcurrentHashMap<>();

    public NotificationStrategyFactory(Map<String, NotificationStrategy> strategyMap) {
        strategyMap
                .values()
                .forEach(s -> strategies.put(s.getType(), s));
    }

    public NotificationStrategy getStrategy(String type) {
        NotificationStrategy strategy = strategies.get(type);
        if(strategy == null) {
            throw new IllegalArgumentException("Неизвестный notification type" + type);
        }
        return strategy;
    }
}
