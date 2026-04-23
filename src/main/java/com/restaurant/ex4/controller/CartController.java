package com.restaurant.ex4.controller;

import com.restaurant.ex4.service.CartService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/cart")
public class CartController {
    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    @PostMapping("/checkout/{productId}")
    public String checkout(@PathVariable Long productId,
                           @RequestParam String customerName,
                           @RequestParam int quantity) {
        return cartService.checkout(productId, customerName, quantity);
    }
}
