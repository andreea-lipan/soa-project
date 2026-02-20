package org.example.notificationservice.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TodoCreatedEvent {
    private String userId;
    private String todoId;
    private String todoText;
    private Boolean todoCompleted;
    private LocalDateTime timestamp;
}