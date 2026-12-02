package com.example.aidemo.queues.consumers;

import com.example.aidemo.config.queues.RabbitMQConfig;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.support.AmqpHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.stereotype.Service;

import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class SalaryConsumer {

    private final Set<String> processedMessageIds =
            ConcurrentHashMap.newKeySet();

    @RabbitListener(queues = RabbitMQConfig.SALARY_QUEUE,concurrency = "3")
    public synchronized void consume(
            String body,
            @Header(AmqpHeaders.MESSAGE_ID) String messageId) {

        if (messageId == null || messageId.isBlank()) {
            throw new IllegalArgumentException(
                    "Message ID is required");
        }

        if (processedMessageIds.contains(messageId)) {
            System.out.println("Duplicate message skipped. messageId={}"+
                    messageId);
            return;
        }

        try {
            System.out.println(Thread.currentThread().getName());
            System.out.println("Processing message. messageId={%s}, body={%s}".formatted( messageId, body) );

            if (body.contains("FAIL")) {
                throw new TransientProcessingException(
                        "Simulated temporary processing failure");
            }

            // Replace this with your actual business operation.
            System.out.println("Salary processed successfully. messageId={%s}".formatted(messageId)
                   );

            processedMessageIds.add(messageId);

        } catch (RuntimeException ex) {
            System.out.println(
                    "Processing failed. messageId={%s}, reason={%s}".formatted(  messageId, ex.getMessage()));
            System.out.println(ex);

            throw ex;
        }
    }

    static class TransientProcessingException
            extends RuntimeException {

        TransientProcessingException(String message) {
            super(message);
        }
    }
}
