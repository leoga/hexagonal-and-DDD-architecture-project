package com.leoga.food.ordering.system.order.service.domain.ports.output.publisher.payment;

import com.leoga.food.ordering.system.domain.event.publisher.DomainEventPublisher;
import com.leoga.food.ordering.system.order.service.domain.event.OrderCreatedEvent;

public interface OrderCreatedPaymentRequestMessagePublisher extends DomainEventPublisher<OrderCreatedEvent> {
}
