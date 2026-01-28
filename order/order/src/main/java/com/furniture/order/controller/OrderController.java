package com.furniture.order.controller;

import com.furniture.order.entity.OrderEntity;
import com.furniture.order.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("furniture/order")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @PostMapping("/add-order")
    public ResponseEntity<OrderEntity> addOrder(@RequestBody OrderEntity entity){
        return new ResponseEntity<>(orderService.addOrder(entity), HttpStatus.CREATED);
    }

    @GetMapping("/get-order-details/{orderId}")
    public ResponseEntity<OrderEntity> getOrderDetails(@PathVariable long orderId){
        return new ResponseEntity<>(orderService.getOrderDetails(orderId), HttpStatus.OK);
    }


}
