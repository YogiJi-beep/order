package com.codedecode.order.mapper;

import com.codedecode.order.dto.OrderDTO;
import com.codedecode.order.entity.Order;

public class Utility {

    public static Order toEntity(OrderDTO dto) {
        if (dto == null) return null;

        Order order = new Order();
        order.setOrderId(dto.getOrderId());
        order.setRestuarant(dto.getRestuarant());
        order.setFooditemsList(dto.getFooditemsList());
        order.setUserDTO(dto.getUserDTO());
        return order;
    }


    public static OrderDTO toDto(Order order) {
        if (order == null) return null;

        OrderDTO orderdto = new OrderDTO();
        orderdto.setOrderId(order.getOrderId());
        orderdto.setRestuarant(order.getRestuarant());
        orderdto.setFooditemsList(order.getFooditemsList());
        orderdto.setUserDTO(order.getUserDTO());
        return orderdto;
    }
}
