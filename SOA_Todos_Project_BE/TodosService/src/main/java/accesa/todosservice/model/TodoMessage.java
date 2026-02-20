package accesa.todosservice.model;

import accesa.todosservice.model.dto.TodoRequest;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TodoMessage {
    private String todoId;
    private String userId;
    private String todoText;
    private Boolean todoCompleted;
    private LocalDateTime createdAt;

    public static TodoMessage fromRequest(TodoRequest request) {
        return TodoMessage.builder()
                .todoId(UUID.randomUUID().toString())
                .userId(request.getUserId())
                .todoText(request.getTodoText())
                .todoCompleted(request.getTodoCompleted())
                .createdAt(LocalDateTime.now())
                .build();
    }
}