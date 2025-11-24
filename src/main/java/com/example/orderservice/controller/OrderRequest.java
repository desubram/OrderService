package com.example.orderservice.controller;

import com.example.orderservice.Constants.OrderStatus;
import com.example.orderservice.Model.OrderModel;
import com.example.orderservice.Service.OrderKafkaPublisher;
import com.example.orderservice.Service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/order")
public class OrderRequest {

    @Autowired
    private OrderService orderService;

    @Autowired
    private OrderKafkaPublisher orderKafkaPublisher;

    @GetMapping("/getAllItem")
    public ResponseEntity<List<OrderModel>> getAllItemList()
    {
        return ResponseEntity.ok(orderService.getAlltemList());
    }

    @PostMapping("/createOrder")
    public ResponseEntity<String> placeOrder(@RequestBody OrderModel orderModel)
    {
        OrderModel orderModelSaved = orderService.createOrder(orderModel);
        if(orderModelSaved != null && orderModelSaved.getOrderStaus() != null)
        {
            if(orderModelSaved.getOrderStaus().equals(OrderStatus.PLACED))
            {
               orderKafkaPublisher.sendMessage(orderModelSaved);
            }
        }
        return ResponseEntity.ok("Order Placed Successfully");
    }

    @DeleteMapping("/deleteOrder/{orderId}")
    public ResponseEntity<?> deleteOrder(@PathVariable long orderId)
    {
        orderService.deleteOrder(orderId);
        return ResponseEntity.noContent().build();
    }
}
