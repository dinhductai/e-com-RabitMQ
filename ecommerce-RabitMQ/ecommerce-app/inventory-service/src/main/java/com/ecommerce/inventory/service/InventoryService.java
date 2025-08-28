package com.ecommerce.inventory.service;

import com.ecommerce.inventory.domain.Product;
import com.ecommerce.inventory.repository.ProductRepository;
import com.ecommerce.order.domain.OrderCreatedEvent;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class InventoryService {
    ProductRepository productRepository;

    @RabbitListener(queues = "inventory.queue")
    public void handleOrderCreated(OrderCreatedEvent event) {
        Product product = productRepository.findById(event.getProductId())
                .orElseThrow(() -> new RuntimeException("Sản phẩm không tồn tại"));
        if (product.getStock() >= event.getQuantity()) {
            product.setStock(product.getStock() - event.getQuantity());
            productRepository.save(product);
            System.out.println("Cập nhật kho cho sản phẩm: " + event.getProductId());
        } else {
            throw new RuntimeException("Hết hàng cho sản phẩm: " + event.getProductId());
        }
    }
}
