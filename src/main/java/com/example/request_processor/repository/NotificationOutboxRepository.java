package com.example.request_processor.repository;

import com.example.request_processor.model.NotificationOutbox;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.UUID;

public interface NotificationOutboxRepository extends JpaRepository<NotificationOutbox, UUID> {

    @Query("SELECT n FROM NotificationOutbox n WHERE n.sent = false ORDER BY n.createdAt ASC")
    List<NotificationOutbox> findUnsentMessages();

}
