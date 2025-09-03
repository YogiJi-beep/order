package com.codedecode.order.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public class OrderDTOFromFE {

    private List<FoodItemsDTO> fooditemsList;

    private  Integer userId;
    @JsonProperty("restaurent") //
    private Restuarant restuarant;

    public List<FoodItemsDTO> getFooditemsList() {
        return fooditemsList;
    }

    public void setFooditemsList(List<FoodItemsDTO> fooditemsList) {
        this.fooditemsList = fooditemsList;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public Restuarant getRestuarant() {
        return restuarant;
    }

    public void setRestuarant(Restuarant restuarant) {
        this.restuarant = restuarant;
    }
}
