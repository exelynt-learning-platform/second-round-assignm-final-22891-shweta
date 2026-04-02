package com.ecommerce.controller;

import com.ecommerce.dto.UserDTO;
import com.ecommerce.mapper.DTOMapper;
import com.ecommerce.model.User;
import com.ecommerce.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public UserDTO register(@RequestBody UserDTO dto) {
        User user = DTOMapper.toUserEntity(dto);
        User savedUser = userService.register(user);
        return DTOMapper.toUserDTO(savedUser);
    }

    @PostMapping("/login")
    public Object login(@RequestParam String email, @RequestParam String password) {
        Optional<User> user = userService.login(email, password);
        if (user.isPresent()) {
            return user.get();
        } else {
            return "Invalid credentials";
        }
    }
}