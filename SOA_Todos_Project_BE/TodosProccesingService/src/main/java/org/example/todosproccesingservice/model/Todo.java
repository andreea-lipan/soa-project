package org.example.todosproccesingservice.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "orders")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Todo {

    @Id
    private String todoId;

    @Column(nullable = false)
    private String userId;

    @Column(nullable = false)
    private String todoText;

    @Column(nullable = false)
    private Boolean todoCompleted;

    @Column(nullable = false)
    private LocalDateTime createdAt;

    @Column(nullable = false)
    private LocalDateTime processedAt;

    private String errorMessage;

    public static Todo fromMessage(TodoMessage message) {
        return Todo.builder()
                .todoId(message.getTodoId())
                .userId(message.getUserId())
                .todoText(message.getTodoText())
                .todoCompleted(message.getTodoCompleted())
                .createdAt(message.getCreatedAt())
                .processedAt(LocalDateTime.now())
                .build();
    }


}