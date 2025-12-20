package com.example.orderservice.service;

import com.example.orderservice.common.APIResponse;
import com.example.orderservice.dto.UserEvent;
import org.springframework.http.ResponseEntity;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;



@Service
public class UserEventConsumerService {


    @KafkaListener(
            topics = "user-register-topic",
            groupId = "order-service-group",
            containerFactory = "kafkaListenerContainerFactory"
    )
    public APIResponse<UserEvent> consume(Object event) {
        System.out.println("Consumed from Kafka: " + event);
        APIResponse apiResponse = new APIResponse();
        try {

            apiResponse.setData(event);
            apiResponse.setStatus(200);
            apiResponse.setMessage("Consumed from Kafka");
        }
        catch (Exception e) {
            e.printStackTrace();
            apiResponse.setMessage("Consumed from Kafka");
            apiResponse.setStatus(500);

        }

        return apiResponse;

    }


}

