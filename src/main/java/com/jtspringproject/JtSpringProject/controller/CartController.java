package com.jtspringproject.JtSpringProject.controller;

import com.jtspringproject.JtSpringProject.dto.CartRequest;
import com.jtspringproject.JtSpringProject.entity.Cart;
import com.jtspringproject.JtSpringProject.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;

@RestController
@RequestMapping("/api/cart")
public class CartController {

    @Autowired
    private CartService cartService;

    @GetMapping
    public Cart viewCart(Principal principal) {
        return cartService.getCartForUser(principal.getName());
    }

    @PostMapping("/add")
    public Cart addToCart(@RequestBody CartRequest request, Principal principal) {
        return cartService.addToCart(principal.getName(), request.getProductId(), request.getQuantity());
    }

    @DeleteMapping("/remove/{productId}")
    public Cart removeFromCart(@PathVariable Long productId, Principal principal) {
        return cartService.removeFromCart(principal.getName(), productId);
    }

    @DeleteMapping("/clear")
    public String clearCart(Principal principal) {
        cartService.clearCart(principal.getName());
        return "Cart cleared";
    }
}
