package com.ratmir.rabbitmq_receiver;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class NotificationService {

    private final NotificationRepository notificationRepository;

    public void send(NotificationRequest notificationRequest) {
        notificationRepository.save(
                Notification.builder()
                        .userId(notificationRequest.userId())
                        .username(notificationRequest.username())
                        .firstname(notificationRequest.firstname())
                        .lastname(notificationRequest.lastname())
                        .message(notificationRequest.message())
                        .sender("Ratmir")
                        .sentAt(LocalDateTime.now())
                        .build()
        );
    }
}
