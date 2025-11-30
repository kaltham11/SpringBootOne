package com.codeline.IMS.DTO;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class ProductDto {
    @NotEmpty(message = "Name must not be empty")
    private String productName;

    @Min(value = 1, message = "The Price should be Grater than zero")
    private Double price;

    @Positive(message = "The available quantity should be Positive")
    private Integer availableQuantity;

    @NotEmpty(message = "category must not be empty")
    private String category;

}
