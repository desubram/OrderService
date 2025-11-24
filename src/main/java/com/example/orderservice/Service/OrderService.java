package com.example.orderservice.Service;

import com.example.orderservice.Constants.OrderStatus;
import com.example.orderservice.Model.OrderModel;
import com.example.orderservice.entity.OrderEntity;
import com.example.orderservice.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    public List<OrderModel> getAlltemList() {
        return OrderModel.convertToOrderModelList(orderRepository.findAll());
    }

    public OrderModel createOrder(OrderModel orderModel) {
        OrderEntity orderEntity = OrderModel.convertToOrderEntity(orderModel);
        orderEntity.setOrderStatus(OrderStatus.PLACED);
        return OrderModel.convertToOrderModel(orderRepository.save(orderEntity));
    }


    public void deleteOrder(long id) {
        Optional<OrderEntity> orderEntity = orderRepository.findById(id);
        orderEntity.ifPresent(entity -> orderRepository.delete(entity));
    }

}
