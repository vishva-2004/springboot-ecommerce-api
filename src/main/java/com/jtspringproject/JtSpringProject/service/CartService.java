package com.jtspringproject.JtSpringProject.service;

import com.jtspringproject.JtSpringProject.entity.Cart;
import com.jtspringproject.JtSpringProject.entity.CartItem;
import com.jtspringproject.JtSpringProject.entity.Product;
import com.jtspringproject.JtSpringProject.entity.User;
import com.jtspringproject.JtSpringProject.repository.CartRepository;
import com.jtspringproject.JtSpringProject.repository.ProductRepository;
import com.jtspringproject.JtSpringProject.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@Transactional
public class CartService {

    @Autowired
    private CartRepository cartRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private UserRepository userRepository;

    public Cart getCartForUser(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return cartRepository.findByUserId(user.getId())
                .orElseGet(() -> {
                    Cart newCart = new Cart();
                    newCart.setUser(user);
                    return cartRepository.save(newCart);
                });
    }

    public Cart addToCart(String username, Long productId, int quantity) {
        Cart cart = getCartForUser(username);

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found with ID: " + productId));

        if (product.getQuantity() < quantity) {
            throw new RuntimeException("Not enough stock. Available: " + product.getQuantity());
        }

        // If product already in cart, just increase the quantity
        Optional<CartItem> existingItem = cart.getItems().stream()
                .filter(item -> item.getProduct().getId().equals(productId))
                .findFirst();

        if (existingItem.isPresent()) {
            existingItem.get().setQuantity(existingItem.get().getQuantity() + quantity);
        } else {
            CartItem newItem = new CartItem();
            newItem.setCart(cart);
            newItem.setProduct(product);
            newItem.setQuantity(quantity);
            cart.getItems().add(newItem);
        }

        return cartRepository.save(cart);
    }

    public Cart removeFromCart(String username, Long productId) {
        Cart cart = getCartForUser(username);

        cart.getItems().removeIf(item -> item.getProduct().getId().equals(productId));

        return cartRepository.save(cart);
    }

    public void clearCart(String username) {
        Cart cart = getCartForUser(username);
        cart.getItems().clear();
        cartRepository.save(cart);
    }
}
