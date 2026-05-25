package com.example.ex1.service;

import com.example.ex1.dto.AddCartItemRequest;
import com.example.ex1.entity.CartItem;
import com.example.ex1.repository.CartItemRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class CartItemService {
    private final CartItemRepository cartItemRepository;
    public CartItem addToCart(AddCartItemRequest request) {
        log.info("Nhận request thêm sản phẩm: userId={}, productId={}, quantity={}",
                request.getUserId(),
                request.getProductId(),
                request.getQuantity());
        CartItem cartItem = cartItemRepository
                .findByUserIdAndProductId(
                        request.getUserId(),
                        request.getProductId()
                )
                .map(existingItem -> {
                    int newQuantity = existingItem.getQuantity() + request.getQuantity();
                    existingItem.setQuantity(newQuantity);
                    log.info("Sản phẩm đã tồn tại -> cộng dồn quantity={}", newQuantity);
                    return existingItem;
                })
                .orElseGet(() -> {log.info("Tạo mới sản phẩm trong giỏ");
                    return CartItem.builder()
                            .userId(request.getUserId())
                            .productId(request.getProductId())
                            .quantity(request.getQuantity())
                            .build();
                });

        CartItem savedItem = cartItemRepository.save(cartItem);
        log.info("Thêm giỏ hàng thành công: id={}",
                savedItem.getId());
        return savedItem;
    }

    public List<CartItem> getCartByUserId(String userId) {
        log.info("Lấy giỏ hàng userId={}", userId);
        return cartItemRepository.findByUserId(userId);
    }

    public List<CartItem> getAll() {
        log.info("Lấy toàn bộ CartItem");
        return cartItemRepository.findAll();
    }

    public CartItem getById(Long id) {
        log.info("Tìm CartItem id={}", id);
        return cartItemRepository.findById(id).orElseThrow(() -> new RuntimeException("Không tìm thấy CartItem"));
    }

    public CartItem update(Long id, AddCartItemRequest request) {
        CartItem cartItem = getById(id);
        cartItem.setUserId(request.getUserId());
        cartItem.setProductId(request.getProductId());
        cartItem.setQuantity(request.getQuantity());
        log.info("Cập nhật CartItem id={}", id);
        return cartItemRepository.save(cartItem);
    }

    public void delete(Long id) {
        CartItem cartItem = getById(id);
        log.info("Xóa CartItem id={}", id);
        cartItemRepository.delete(cartItem);
    }
}