package org.example.todosproccesingservice.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.todosproccesingservice.model.Todo;
import org.example.todosproccesingservice.model.TodoCreatedEvent;
import org.example.todosproccesingservice.model.TodoMessage;
import org.example.todosproccesingservice.persistence.TodoRepository;
import org.example.todosproccesingservice.service.kafka.FaasTriggerPublisher;
import org.example.todosproccesingservice.service.kafka.TodoEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
public class TodoProccesingService {

    private final TodoRepository todoRepository;
    private final TodoEventPublisher todoEventPublisher;
    private final FaasTriggerPublisher faasTriggerPublisher;
    private final LambdaService lambdaService;

    @Transactional
    public void processTodo(TodoMessage message) {
        log.info("Processing todo: todoId={}", message.getTodoId());

        // Simulate some business logic processing
        try {
            // Check for duplicate
            if (todoRepository.existsById(message.getTodoId())) {
                log.warn("Duplicate todo detected: todoId={}", message.getTodoId());
                return; // Idempotent - skip duplicates
            }

            // Simulate processing time
//            Thread.sleep(2000);

            // Create order entity
            Todo todo = Todo.fromMessage(message);

            // Save to database
            todoEventPublisher.publish(new TodoCreatedEvent(todoRepository.save(todo)));
            sendEmail(todo);

            lambdaService.invokeLogger("Todo processed: " + todo.getTodoId());

            log.info("Todo processed successfully: todoId={}", message.getTodoId());

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Processing interrupted", e);
        } catch (Exception e) {
            log.error("Unexpected error processing todo: todoId={}", message.getTodoId(), e);
            throw new RuntimeException("Failed to process todo", e);
        }
    }

    private void sendEmail(Todo todo) {
        faasTriggerPublisher.triggerEmail(
                todo.getUserId(),
                "Todo Confirmation - " + todo.getTodoId(),
                "You have a new task to do" + todo.getTodoText()
        );
    }
}