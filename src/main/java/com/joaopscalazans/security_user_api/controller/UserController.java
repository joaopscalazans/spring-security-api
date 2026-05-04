package com.joaopscalazans.security_user_api.controller;

import com.joaopscalazans.security_user_api.dto.UserResponse;
import com.joaopscalazans.security_user_api.dto.UserUpdate;
import com.joaopscalazans.security_user_api.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("me")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public ResponseEntity<UserResponse> me(Authentication authentication) {
        return ResponseEntity.ok(userService.findByUsername(authentication.getName()));
    }

    @PatchMapping
    public ResponseEntity<UserResponse> update(@RequestBody UserUpdate dto, Authentication authentication) {
        return ResponseEntity.ok(userService.updateUser(authentication.getName(),dto));
    }

}
