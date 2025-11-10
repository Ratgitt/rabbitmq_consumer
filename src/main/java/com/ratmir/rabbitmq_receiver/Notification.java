package com.ratmir.rabbitmq_receiver;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@ToString
@EqualsAndHashCode
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
public class Notification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer notificationId;

    private Long userId;
    private String username;
    private String firstname;
    private String lastname;

    private String message;
    private String sender;
    private LocalDateTime sentAt;
}



