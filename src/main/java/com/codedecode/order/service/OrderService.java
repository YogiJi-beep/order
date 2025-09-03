package com.codedecode.order.service;

import com.codedecode.order.dto.OrderDTO;
import com.codedecode.order.dto.OrderDTOFromFE;
import com.codedecode.order.dto.UserDTO;
import com.codedecode.order.entity.Order;
import com.codedecode.order.repo.OrderRepo;
import com.netflix.discovery.converters.Auto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import static com.codedecode.order.mapper.Utility.toDto;

@Service
public class OrderService {

    @Autowired
    OrderRepo orderrepo;

    @Autowired
    SequnceGenerator sequnceGenerator;

    @Autowired
    RestTemplate restTemplate;
    public OrderDTO saveOrderIndb(OrderDTOFromFE orderDetails) {
      int newOrderId=  sequnceGenerator.generateNextOrderId();

        UserDTO userDTO = fetchOrderDetailsFromUser(orderDetails.getUserId());
        Order orderToBeSaved= new Order( newOrderId,orderDetails.getFooditemsList(), orderDetails.getRestuarant(), userDTO );
        orderToBeSaved= orderrepo.save(orderToBeSaved);
return toDto(orderToBeSaved);
    }

    private UserDTO fetchOrderDetailsFromUser(Integer userId) {

        UserDTO  userDTO= restTemplate.getForObject("http://userinfo/user/fetchUserById/"+userId, UserDTO.class);
   return userDTO;
    }
}
