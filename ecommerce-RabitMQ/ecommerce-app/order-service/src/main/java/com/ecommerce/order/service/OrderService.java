package com.ecommerce.order.service;

import com.ecommerce.order.domain.Order;
import com.ecommerce.order.domain.OrderCreatedEvent;
import com.ecommerce.order.repository.OrderRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class OrderService {
    OrderRepository orderRepository;
    RabbitTemplate rabbitTemplate;

    public Order createOder(Order order) {
        order.setStatus("PENDING");
        Order savedOrder = orderRepository.save(order);

        OrderCreatedEvent event = new OrderCreatedEvent();
        event.setOrderId(savedOrder.getId());
        event.setProductId(savedOrder.getProductId());
        event.setQuantity(savedOrder.getQuantity());
        event.setCustomerEmail(savedOrder.getCustomerEmail());

        rabbitTemplate.convertAndSend("ecommerce.exchange", "inventory.process", event);
        rabbitTemplate.convertAndSend("ecommerce.exchange", "notification.send", event);

        return savedOrder;
    }
}
