package com.example.OnlineCourse.services;

import com.example.OnlineCourse.dtos.basket.BasketAddDto;
import com.example.OnlineCourse.dtos.basket.BasketUserDto;

import java.util.List;

public interface BasketService {
    List<BasketUserDto> getBasketItems(String email);

    void createBasketItem(BasketAddDto basketAddDto, String email);
    void deleteBasketItem(Long basketId);

    void increaseQuantity(Long basketId);

    void decreaseQuantity(Long basketId);

    void clearCart(String email);
}
