package com.example.orderservice.Service;

import com.example.orderservice.Model.OrderModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class OrderKafkaPublisher {

    @Autowired
    private KafkaTemplate<String, OrderModel> kafkaTemplate;

    public void sendMessage(OrderModel orderModel)
    {
        kafkaTemplate.send("shopping_order_topic", orderModel);
    }
}
