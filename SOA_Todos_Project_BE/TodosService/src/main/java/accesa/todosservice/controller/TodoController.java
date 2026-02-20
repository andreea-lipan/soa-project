package accesa.todosservice.controller;

import accesa.todosservice.model.TodoMessage;
import accesa.todosservice.model.dto.TodoRequest;
import accesa.todosservice.service.TodoPublisher;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/todos")
@Slf4j
public class TodoController {

    @Autowired
    private TodoPublisher todoPublisher;

    @PostMapping
    public ResponseEntity<Map<String, String>> createTodo(@RequestBody TodoRequest request) {
        log.info("Received todo request: todotext={}", request.getTodoText());

        // Convert to message and publish
        TodoMessage todoMessage = TodoMessage.fromRequest(request);
        todoPublisher.publishOrder(todoMessage);

        // Return immediately with 202 Accepted
        Map<String, String> response = new HashMap<>();
        response.put("todoId", todoMessage.getTodoId());
        response.put("status", "PENDING");
        response.put("message", "Todo received and queued for processing");

        return ResponseEntity.status(HttpStatus.ACCEPTED).body(response);
    }

    @PutMapping
    public ResponseEntity<Map<String, String>> updateTodo(@RequestBody TodoRequest request) {
        log.info("Received todo request: todotext={}", request.getTodoText());

        // Convert to message and publish
        TodoMessage todoMessage = TodoMessage.fromRequest(request);
        todoPublisher.publishOrder(todoMessage);

        // Return immediately with 202 Accepted
        Map<String, String> response = new HashMap<>();
        response.put("todoId", todoMessage.getTodoId());
        response.put("status", "PENDING");
        response.put("message", "Todo received and queued for processing");

        return ResponseEntity.status(HttpStatus.ACCEPTED).body(response);
    }

    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("Order Service is running");
    }
}