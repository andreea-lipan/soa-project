package org.example.todosproccesingservice.model;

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

    public TodoCreatedEvent(Todo todo){
        this.todoId = todo.getTodoId();
        this.userId = todo.getUserId();
        this.todoText = todo.getTodoText();
        this.todoCompleted = todo.getTodoCompleted();
        this.timestamp = todo.getCreatedAt();
    }
}