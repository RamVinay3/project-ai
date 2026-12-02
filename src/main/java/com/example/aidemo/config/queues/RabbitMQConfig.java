package com.example.aidemo.config.queues;


import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.QueueBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration
public class RabbitMQConfig {

    public final static String NOTIFICATION_QUEUE="notification-queue";
    public final static String AUDIT_QUEUE = "audit-queue";
    public final static String ANALYTICS_QUEUE = "analytics-queue";

    public final static String ROUTING_SALARY_DLQ="salary-dlq";
    public final static String SALARY_QUEUE="salary-queue";


    @Bean
    public Queue notificationQueue(){
        return new Queue(NOTIFICATION_QUEUE,true);
    }
    @Bean
    public Queue auditQueue(){
        return new Queue(AUDIT_QUEUE,true);
    }

    @Bean
    public Queue analyticsQueue(){
        return new Queue(ANALYTICS_QUEUE,true);
    }

    @Bean
    public Queue salaryQueueWithDLQ(){
        return QueueBuilder.durable(SALARY_QUEUE).
                deadLetterExchange("").
                deadLetterRoutingKey(ROUTING_SALARY_DLQ).
                build();
    }

    @Bean
    public Queue salaryDlq() {
        return new Queue(ROUTING_SALARY_DLQ, true);
    }

}
