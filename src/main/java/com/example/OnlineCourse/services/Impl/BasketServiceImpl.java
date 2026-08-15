package com.example.OnlineCourse.services.Impl;

import com.example.OnlineCourse.dtos.basket.BasketAddDto;
import com.example.OnlineCourse.dtos.basket.BasketUserDto;
import com.example.OnlineCourse.models.Basket;
import com.example.OnlineCourse.models.Product;
import com.example.OnlineCourse.models.User;
import com.example.OnlineCourse.repository.BasketRepository;
import com.example.OnlineCourse.services.BasketService;
import com.example.OnlineCourse.services.ProductService;
import com.example.OnlineCourse.services.UserService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BasketServiceImpl implements BasketService {

    private final BasketRepository basketRepository;
    private final ProductService productService;
    private final UserService userService;
    private final ModelMapper modelMapper;

    @Override
    public List<BasketUserDto> getBasketItems(String email) {
        User user = userService.getUserByEmail(email);
        List<Basket> basketList = user.getBaskets();

        if (basketList != null && !basketList.isEmpty()) {
            return basketList.stream()
                    .filter(basket -> basket.getProduct() != null)
                    .map(basket -> modelMapper.map(basket, BasketUserDto.class))
                    .toList();
        }
        return List.of();
    }

    @Override
    public void createBasketItem(BasketAddDto basketAddDto, String email) {
        User user = userService.getUserByEmail(email);
        Product product = productService.getProductById(basketAddDto.getProductId());
        Basket findProductBasket = basketRepository.findByProductIdAndUserId(basketAddDto.getProductId(), user.getId());

        if (findProductBasket != null) {
            findProductBasket.setQuantity(findProductBasket.getQuantity() + 1);
            basketRepository.save(findProductBasket);
            return;
        }

        Basket basket = new Basket();
        basket.setQuantity(1);
        basket.setProduct(product);
        basket.setUser(user);
        basketRepository.save(basket);
    }

    @Override
    public void deleteBasketItem(Long basketId) {
        basketRepository.deleteById(basketId);
    }

    @Override
    public void increaseQuantity(Long basketId) {
        Basket basket = basketRepository.findById(basketId)
                .orElseThrow(() -> new RuntimeException("Səbət elementi tapılmadı"));
        basket.setQuantity(basket.getQuantity() + 1);
        basketRepository.save(basket);
    }

    @Override
    public void decreaseQuantity(Long basketId) {
        Basket basket = basketRepository.findById(basketId)
                .orElseThrow(() -> new RuntimeException("Səbət elementi tapılmadı"));
        if (basket.getQuantity() > 1) {
            basket.setQuantity(basket.getQuantity() - 1);
            basketRepository.save(basket);
        } else {
            basketRepository.delete(basket);
        }
    }

    @Override
    public void clearCart(String email) {
        User user = userService.getUserByEmail(email);
        List<Basket> userBaskets = basketRepository.findByUserId(user.getId());
        basketRepository.deleteAll(userBaskets);
    }
}