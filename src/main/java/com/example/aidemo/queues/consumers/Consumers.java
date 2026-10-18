package com.example.aidemo.queues.consumers;

import com.example.aidemo.config.queues.RabbitMQConfig;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
public class Consumers {

    @RabbitListener(
            queues = RabbitMQConfig.NOTIFICATION_QUEUE,
            concurrency = "3"
    )
    public void consumeNotification(Object message)  throws InterruptedException {
        System.out.println("project-ai  notification consumer"+
                Thread.currentThread().getName()
                        + " processing: "
                        + message
        );
        Thread.sleep(10000);

    }
    @RabbitListener(
            queues = RabbitMQConfig.AUDIT_QUEUE,
            concurrency = "3"
    )
    public void consumeAudit(Object message)  throws InterruptedException {
        System.out.println("project-ai  audit consumer"+
                Thread.currentThread().getName()
                + " processing: "
                + message
        );
        Thread.sleep(10000);

    }

    @RabbitListener(
            queues = RabbitMQConfig.ANALYTICS_QUEUE,
            concurrency = "1"
    )
    public void consumeAnalytics(String message)  throws InterruptedException {
        System.out.println("project-ai  Analytics consumer"+
                Thread.currentThread().getName()
                + " processing: "
                + message
        );
        Thread.sleep(10000);

    }

}
