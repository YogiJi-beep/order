package com.codedecode.order.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public class OrderDTO {

    private Integer orderId;
    private List<FoodItemsDTO> fooditemsList;
    @JsonProperty("restaurent")
    private Restuarant restuarant;

    private UserDTO userDTO;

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
