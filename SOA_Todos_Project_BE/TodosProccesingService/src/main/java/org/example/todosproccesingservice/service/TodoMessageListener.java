package org.example.todosproccesingservice.service;

import com.rabbitmq.client.Channel;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.todosproccesingservice.model.TodoMessage;
import org.springframework.amqp.core.Message;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.support.AmqpHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
@RequiredArgsConstructor
@Slf4j
public class TodoMessageListener {

    private final TodoProccesingService todoProcessingService;

    @RabbitListener(queues = "${rabbitmq.queue}", ackMode = "MANUAL")
    public void handletodoMessage(
            @Payload TodoMessage todoMessage,
            Channel channel,
            @Header(AmqpHeaders.DELIVERY_TAG) long deliveryTag,
            Message message) {

        log.info("Received Todo message: TodoId={}", todoMessage.getTodoId());

        try {
            // Process the To do
            todoProcessingService.processTodo(todoMessage);

            // Manually acknowledge the message
            channel.basicAck(deliveryTag, false);
            log.info("Message acknowledged: TodoId={}", todoMessage.getTodoId());

        } catch (Exception e) {
            log.error("Error processing Todo message: TodoId={}", todoMessage.getTodoId(), e);

            try {
                // Check if this is a redelivered message
                Boolean redelivered = message.getMessageProperties().getRedelivered();

                if (Boolean.TRUE.equals(redelivered)) {
                    // Message has been redelivered, send to DLQ
                    log.error("Message redelivered, rejecting to DLQ: TodoId={}", todoMessage.getTodoId());
                    channel.basicReject(deliveryTag, false); // false = don't requeue
                } else {
                    // First failure, requeue for retry
                    log.warn("First failure, requeuing message: TodoId={}", todoMessage.getTodoId());
                    channel.basicNack(deliveryTag, false, true); // true = requeue
                }

            } catch (IOException ioException) {
                log.error("Failed to reject/nack message", ioException);
            }
        }
    }
}