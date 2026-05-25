package com.example.ex1.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NonNull;
import lombok.Setter;

@Getter
@Setter
public class AddCartItemRequest {
    @NotBlank(message = "userId khong dc de trong")
    private String userId;

    @NotBlank(message = "productID khong duoc de trong")
    private String productId;

    @NotNull(message = "so luong khong duoc de trong")
    @Min(value = 1, message = "quantity phai lon hon 0")
    private Integer quantity;
}
