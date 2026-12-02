package com.example.aidemo.kafka.consumers;

import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class SalaryEventConsumer {
    private final String SALARY_TOPIC="salary-events";


    @KafkaListener(topics=SALARY_TOPIC ,
            groupId = "salary-consumer-group",
            concurrency = "3")
    public void consume(String msg) throws  InterruptedException{
        log.info("Received salary event: {} - thread {}", msg,Thread.currentThread().getName());
        Thread.sleep(10000);
    }

    @KafkaListener(
            topics = {
                    "salary-events",
                    "employee-events",
                    "department-events"
            },
            groupId = "reporting-group"
    )
    public void consume1(String message) {
        log.info("Received event: {}", message);
    }


}
