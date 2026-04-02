package com.ecommerce.controller;

import com.ecommerce.model.Order;
import com.ecommerce.model.User;
import com.ecommerce.service.OrderService;
import com.ecommerce.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @Autowired
    private UserService userService;

    @PostMapping("/place")
    public String placeOrder(@RequestParam String email) {
        User user = userService.findByEmail(email);
        return orderService.placeOrder(user);
    }

    @GetMapping("/user")
    public List<Order> getOrders(@RequestParam String email) {
        User user = userService.findByEmail(email);
        return orderService.getOrdersByUser(user);
    }
}