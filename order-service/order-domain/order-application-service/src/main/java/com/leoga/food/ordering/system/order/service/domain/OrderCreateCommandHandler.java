package com.leoga.food.ordering.system.order.service.domain;

import com.leoga.food.ordering.system.order.service.domain.dto.create.CreateOrderCommand;
import com.leoga.food.ordering.system.order.service.domain.dto.create.CreateOrderResponse;
import com.leoga.food.ordering.system.order.service.domain.entity.Customer;
import com.leoga.food.ordering.system.order.service.domain.entity.Order;
import com.leoga.food.ordering.system.order.service.domain.entity.Restaurant;
import com.leoga.food.ordering.system.order.service.domain.event.OrderCreatedEvent;
import com.leoga.food.ordering.system.order.service.domain.exception.OrderDomainException;
import com.leoga.food.ordering.system.order.service.domain.mapper.OrderDataMapper;
import com.leoga.food.ordering.system.order.service.domain.ports.output.publisher.payment.OrderCreatedPaymentRequestMessagePublisher;
import com.leoga.food.ordering.system.order.service.domain.ports.output.repository.CustomerRepository;
import com.leoga.food.ordering.system.order.service.domain.ports.output.repository.OrderRepository;
import com.leoga.food.ordering.system.order.service.domain.ports.output.repository.RestaurantRepository;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.UUID;

@Slf4j
@Component
@RequiredArgsConstructor
public class OrderCreateCommandHandler {

    private final OrderCreateHelper orderCreateHelper;
    private final OrderDataMapper orderDataMapper;
    private final OrderCreatedPaymentRequestMessagePublisher orderCreatedPaymentRequestMessagePublisher;


    public CreateOrderResponse createOrder(CreateOrderCommand createOrderCommand) {
        OrderCreatedEvent orderCreatedEvent = orderCreateHelper.persistOrder(createOrderCommand);
        log.info("Order is created with id: {}", orderCreatedEvent.getOrder().getId().getValue());
        orderCreatedPaymentRequestMessagePublisher.publish(orderCreatedEvent);
        return orderDataMapper.orderToCreateOrderResponse(orderCreatedEvent.getOrder());
    }

}
