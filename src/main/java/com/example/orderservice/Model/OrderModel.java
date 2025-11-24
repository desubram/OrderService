package com.example.orderservice.Model;

import com.example.orderservice.Constants.OrderStatus;
import com.example.orderservice.entity.OrderEntity;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;
import java.util.stream.Collectors;

@Data
@AllArgsConstructor
public class OrderModel {
    private long orderId;
    private String productName;
    private int noOfQuantity;
    private double productPrice;
    private OrderStatus orderStaus;
    private long productId;
    private long userId;


    public static OrderEntity convertToOrderEntity(OrderModel orderModel)
    {
        return new OrderEntity(orderModel.getOrderId(), orderModel.getProductName(),orderModel.getNoOfQuantity(),
                orderModel.getProductPrice(),orderModel.getOrderStaus(),orderModel.getProductId()
                ,orderModel.getUserId());

    }

    public static List<OrderEntity> convertToOrderEntityList(List<OrderModel> orderModelList)
    {
        return orderModelList.stream().map(OrderModel::convertToOrderEntity).collect(Collectors.toList());
    }

    public static OrderModel convertToOrderModel(OrderEntity orderEntity)
    {
        return new OrderModel(orderEntity.getOrderId(), orderEntity.getProductName()
                ,orderEntity.getNoOfQuantity(),orderEntity.getProductPrice(),orderEntity.getOrderStatus()
                ,orderEntity.getProductId(), orderEntity.getUserId());
    }

    public static List<OrderModel> convertToOrderModelList(List<OrderEntity> orderEntityList)
    {
        return orderEntityList.stream().map(OrderModel::convertToOrderModel).collect(Collectors.toList());
    }
}
