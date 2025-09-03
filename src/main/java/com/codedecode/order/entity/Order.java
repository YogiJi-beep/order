package com.codedecode.order.entity;

import com.codedecode.order.dto.FoodItemsDTO;
import com.codedecode.order.dto.Restuarant;
import com.codedecode.order.dto.UserDTO;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Document("order")
public class Order {

    private Integer orderId;
    private List<FoodItemsDTO> fooditemsList;
    private Restuarant restuarant;

    private UserDTO userDTO;

    public Order(Integer orderId, List<FoodItemsDTO> fooditemsList, Restuarant restuarant, UserDTO userDTO) {
        this.orderId = orderId;
        this.fooditemsList = fooditemsList;
        this.restuarant = restuarant;
        this.userDTO = userDTO;
    }

    public Order() {

    }

    public Integer getOrderId() {
        return orderId;
    }

    public void setOrderId(Integer orderId) {
        this.orderId = orderId;
    }

    public List<FoodItemsDTO> getFooditemsList() {
        return fooditemsList;
    }

    public void setFooditemsList(List<FoodItemsDTO> fooditemsList) {
        this.fooditemsList = fooditemsList;
    }

    public Restuarant getRestuarant() {
        return restuarant;
    }

    public void setRestuarant(Restuarant restuarant) {
        this.restuarant = restuarant;
    }

    public UserDTO getUserDTO() {
        return userDTO;
    }

    public void setUserDTO(UserDTO userDTO) {
        this.userDTO = userDTO;
    }
}
