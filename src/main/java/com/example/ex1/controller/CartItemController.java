package com.example.ex1.controller;

import com.example.ex1.dto.AddCartItemRequest;
import com.example.ex1.entity.CartItem;
import com.example.ex1.service.CartItemService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
@Slf4j
public class CartItemController {
    private final CartItemService cartItemService;
    @PostMapping("/add")
    public CartItem addToCart(@Valid @RequestBody AddCartItemRequest request) {
        log.info("Controller nhận request add cart");
        return cartItemService.addToCart(request);
    }

    @GetMapping("/{userId}")
    public List<CartItem> getCartByUserId(@PathVariable String userId) {
        return cartItemService.getCartByUserId(userId);
    }

    @GetMapping
    public List<CartItem> getAll() {
        return cartItemService.getAll();
    }

    @GetMapping("/item/{id}")
    public CartItem getById(@PathVariable Long id) {
        return cartItemService.getById(id);
    }

    @PutMapping("/item/{id}")
    public CartItem update(@PathVariable Long id, @Valid @RequestBody
            AddCartItemRequest request) {
        return cartItemService.update(id, request);
    }

    @DeleteMapping("/item/{id}")
    public String delete(@PathVariable Long id) {
        cartItemService.delete(id);
        return "Xóa thành công";
    }
}