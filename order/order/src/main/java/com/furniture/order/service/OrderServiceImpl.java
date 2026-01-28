package com.furniture.order.service;

import com.furniture.order.entity.OrderEntity;
import com.furniture.order.repositories.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrderServiceImpl implements OrderService{

    @Autowired
    private OrderRepository orderRepository;

    @Override
    public OrderEntity addOrder(OrderEntity entity) {
        return orderRepository.save(entity);
    }

    @Override
    public OrderEntity getOrderDetails(long orderId) {
        return orderRepository.findById(orderId).orElseThrow(()-> new RuntimeException("order details is not present with this orderId :"+orderId));
    }
}
