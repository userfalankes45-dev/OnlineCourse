package com.example.OnlineCourse.dtos.basket;



import com.example.OnlineCourse.dtos.product.ProductDto;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class BasketUserDto {

    private long id;
    private ProductDto product;
    private int quantity;

}
