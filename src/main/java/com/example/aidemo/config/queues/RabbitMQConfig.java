package com.example.aidemo.config.queues;


import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration
public class RabbitMQConfig {

    public final static String NOTIFICATION_QUEUE="notification-queue";
    public final static String AUDIT_QUEUE = "audit-queue";
    public final static String ANALYTICS_QUEUE = "analytics-queue";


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



}
