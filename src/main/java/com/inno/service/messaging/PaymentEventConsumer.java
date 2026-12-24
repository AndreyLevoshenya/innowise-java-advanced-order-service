package com.inno.service.messaging;

import com.inno.service.OrderService;
import com.inno.service.event.CreatePaymentEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class PaymentEventConsumer {

    private final OrderService orderService;

    public PaymentEventConsumer(OrderService orderService) {
        this.orderService = orderService;
    }

    @KafkaListener(
            topics = "${app.kafka.topics.payment-created}",
            groupId = "${spring.kafka.consumer.group-id}"
    )
    public void consume(CreatePaymentEvent event) {

        orderService.updateOrderStatus(
                event.orderId(),
                event.status()
        );
    }
}