package com.joaopscalazans.security_user_api.controller;

import com.joaopscalazans.security_user_api.dto.UserDTO;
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
    public ResponseEntity<UserDTO> me(Authentication authentication) {
        return ResponseEntity.ok(userService.findByUsername(authentication.getName()));
    }

    @PatchMapping
    public ResponseEntity<UserDTO> update(@RequestBody UserDTO userDTO, Authentication authentication) {
        return ResponseEntity.ok(userService.updateUser(authentication.getName(),userDTO));
    }

}
