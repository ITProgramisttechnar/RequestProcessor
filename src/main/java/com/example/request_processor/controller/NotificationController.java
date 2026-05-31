package com.example.request_processor.controller;

import com.example.request_processor.constant.ApiConstant;
import com.example.request_processor.request.NotificationRequest;
import com.example.request_processor.service.NotificationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping(ApiConstant.NOTIFICATION_API)
@RequiredArgsConstructor
public class NotificationController {

    private final NotificationService notificationService;

    @PostMapping
    public ResponseEntity<Void> sendNotification(@Valid @RequestBody NotificationRequest request) {
        log.info("Получен запрос сообщения type: {}, message: {}", request.getType(), request.getMessage());
        notificationService.processNotification(request.getType(), request.getMessage());
        return ResponseEntity.accepted().build();
    }
}
