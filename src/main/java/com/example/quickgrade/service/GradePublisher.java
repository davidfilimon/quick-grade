package com.example.quickgrade.service;

import com.example.quickgrade.config.RabbitConfig;
import com.example.quickgrade.model.GradeEvent;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

@Service
public class GradePublisher {

    private final RabbitTemplate rabbitTemplate;

    public GradePublisher(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void sendGrade(GradeEvent event) {
        rabbitTemplate.convertAndSend(
                RabbitConfig.EXCHANGE,
                RabbitConfig.ROUTING_KEY,
                event
        );
        System.out.println("Sent grade event: " + event);
    }
}
