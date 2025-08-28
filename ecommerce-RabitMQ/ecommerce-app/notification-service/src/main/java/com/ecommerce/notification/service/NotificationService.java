package com.ecommerce.notification.service;

import com.ecommerce.order.domain.OrderCreatedEvent;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {
    @RabbitListener(queues = "notification.queue")
    public void sendNotification(OrderCreatedEvent event) {
        System.out.println("Gửi email đến: " + event.getCustomerEmail());
        // Mô phỏng gửi email (sử dụng JavaMailSender trong sản xuất)
        System.out.println("Email đã gửi cho đơn hàng: " + event.getOrderId());
    }
}