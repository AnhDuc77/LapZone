package com.lapzone.lapzone.controller;

import com.lapzone.lapzone.dto.ApiResponse;
import com.lapzone.lapzone.dto.CartDto;
import com.lapzone.lapzone.security.UserDetailsImpl;
import com.lapzone.lapzone.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
public class CartController {
    private final CartService cartService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<CartDto>>> getCart(@AuthenticationPrincipal UserDetailsImpl userDetails) {
        List<CartDto> cart = cartService.getCartByUserId(userDetails.getId());
        return ResponseEntity.ok(ApiResponse.success(cart));
    }

    @PostMapping("/add")
    public ResponseEntity<ApiResponse<CartDto>> addToCart(
            @AuthenticationPrincipal UserDetailsImpl userDetails,
            @RequestParam Long productId,
            @RequestParam(required = false) Long variantId,
            @RequestParam(defaultValue = "1") Integer quantity
    ) {
        try {
            CartDto cartDto = cartService.addToCart(userDetails.getId(), productId, variantId, quantity);
            return ResponseEntity.ok(ApiResponse.success("Product added to cart", cartDto));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
        }
    }

    @PutMapping("/{cartId}")
    public ResponseEntity<ApiResponse<CartDto>> updateCartItem(
            @PathVariable Long cartId,
            @RequestParam Integer quantity
    ) {
        try {
            CartDto cartDto = cartService.updateCartItem(cartId, quantity);
            return ResponseEntity.ok(ApiResponse.success("Cart updated", cartDto));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
        }
    }

    @DeleteMapping("/{cartId}")
    public ResponseEntity<ApiResponse<Void>> removeFromCart(@PathVariable Long cartId) {
        cartService.removeFromCart(cartId);
        return ResponseEntity.ok(ApiResponse.success("Item removed from cart", null));
    }

    @DeleteMapping("/clear")
    public ResponseEntity<ApiResponse<Void>> clearCart(@AuthenticationPrincipal UserDetailsImpl userDetails) {
        cartService.clearCart(userDetails.getId());
        return ResponseEntity.ok(ApiResponse.success("Cart cleared", null));
    }

    @GetMapping("/count")
    public ResponseEntity<ApiResponse<Long>> getCartCount(@AuthenticationPrincipal UserDetailsImpl userDetails) {
        long count = cartService.getCartCount(userDetails.getId());
        return ResponseEntity.ok(ApiResponse.success(count));
    }
}


