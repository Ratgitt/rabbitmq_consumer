package com.ratmir.rabbitmq_receiver;

public record NotificationRequest(
        Long userId,
        String username,
        String firstname,
        String lastname,
        String message
) {
}