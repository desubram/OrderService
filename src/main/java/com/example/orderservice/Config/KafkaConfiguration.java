package com.example.orderservice.Config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class KafkaConfiguration {

    @Bean
    public NewTopic createOrderTopic() {
        return new NewTopic("shopping_order_topic", 3, (short) 1);
    }
}
