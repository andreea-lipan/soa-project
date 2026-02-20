package accesa.todosservice.service;
import accesa.todosservice.model.TodoMessage;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class TodoPublisher {

    private final RabbitTemplate rabbitTemplate;

    @Value("${rabbitmq.exchange}")
    private String exchange;

    @Value("${rabbitmq.routing-key}")
    private String routingKey;

    public void publishOrder(TodoMessage todoMessage) {
        try {
            log.info("Publishing order to queue: orderId={}", todoMessage.getTodoId());

            rabbitTemplate.convertAndSend(exchange, routingKey, todoMessage);

            log.info("Order published successfully: orderId={}", todoMessage.getTodoId());
        } catch (Exception e) {
            log.error("Failed to publish order: orderId={}", todoMessage.getTodoId(), e);
            throw new RuntimeException("Failed to publish order to message queue", e);
        }
    }
}