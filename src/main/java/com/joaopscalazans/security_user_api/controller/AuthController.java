package com.joaopscalazans.security_user_api.controller;

import com.joaopscalazans.security_user_api.dto.UserDTO;
import com.joaopscalazans.security_user_api.entityjpa.User;
import com.joaopscalazans.security_user_api.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("auth")
public class AuthController {

    private UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

   @PostMapping("register")
    public ResponseEntity<User> register(@RequestBody UserDTO user) {
       return ResponseEntity.status(HttpStatus.CREATED).body(userService.registerUser(user));
   }
}
