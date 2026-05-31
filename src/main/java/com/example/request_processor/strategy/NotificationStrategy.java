package com.example.request_processor.strategy;

import com.example.request_processor.model.NotificationOutbox;

public interface NotificationStrategy {

    void processAndSave(String message, String messageId);
    String getType();
}
