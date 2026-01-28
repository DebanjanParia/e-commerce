package com.furniture.order.service;

import com.furniture.order.entity.OrderEntity;
import org.springframework.stereotype.Service;

@Service
public interface OrderService {

    OrderEntity addOrder(OrderEntity entity);

    OrderEntity getOrderDetails(long orderId);
}
