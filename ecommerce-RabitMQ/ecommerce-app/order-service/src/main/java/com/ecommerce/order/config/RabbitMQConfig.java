package com.ecommerce.order.config;

import org.springframework.amqp.core.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.beans.factory.annotation.Qualifier;

@Configuration
public class RabbitMQConfig {

    @Bean
    public DirectExchange exchange() {
        return new DirectExchange("ecommerce.exchange");
    }

    @Bean
    public Queue inventoryQueue() {
        return new Queue("inventory.queue", false);
    }

    @Bean
    public Queue notificationQueue() {
        return new Queue("notification.queue", false);
    }

    @Bean
    public Binding inventoryBinding(@Qualifier("inventoryQueue") Queue queue, DirectExchange exchange) {
        return BindingBuilder.bind(queue).to(exchange).with("inventory.process");
    }

    @Bean
    public Binding notificationBinding(@Qualifier("notificationQueue") Queue queue, DirectExchange exchange) {
        return BindingBuilder.bind(queue).to(exchange).with("notification.send");
    }
}