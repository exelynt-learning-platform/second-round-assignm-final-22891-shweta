package com.ecommerce.controller;

import com.ecommerce.model.Cart;
import com.ecommerce.model.User;
import com.ecommerce.service.CartService;
import com.ecommerce.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cart")
public class CartController {

    @Autowired
    private CartService cartService;

    @Autowired
    private UserService userService;

    @PostMapping("/add")
    public String addToCart(@RequestParam String email,
                            @RequestParam Long productId,
                            @RequestParam int quantity) {
        cartService.addToCart(email, productId, quantity);
        return "Product added to cart";
    }

    @GetMapping("/view")
    public Cart viewCart(@RequestParam String email) {
        User user = userService.findByEmail(email);
        return cartService.viewCart(user);
    }
}