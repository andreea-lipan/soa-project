package org.example.todosproccesingservice.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TodoMessage {
    private String todoId;
    private String userId;
    private String todoText;
    private Boolean todoCompleted;
    private LocalDateTime createdAt;
}