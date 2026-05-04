package com.joaopscalazans.security_user_api.controller;

import com.joaopscalazans.security_user_api.dto.RefreshRequest;
import com.joaopscalazans.security_user_api.dto.RegisterRequest;
import com.joaopscalazans.security_user_api.dto.TokenResponse;
import com.joaopscalazans.security_user_api.dto.LoginRequest;
import com.joaopscalazans.security_user_api.entityjpa.user.User;
import com.joaopscalazans.security_user_api.service.AuthenticationService;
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

    private final UserService userService;
    private final AuthenticationService authenticationService;

    public AuthController(UserService userService, AuthenticationService authenticationService) {
        this.userService = userService;
        this.authenticationService = authenticationService;
    }

   @PostMapping("register")
    public ResponseEntity<User> register(@RequestBody RegisterRequest user) {
       return ResponseEntity.status(HttpStatus.CREATED).body(userService.registerUser(user));
   }

   @PostMapping("login")
    public ResponseEntity<TokenResponse> login(@RequestBody LoginRequest user) {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(authenticationService.login(user));
   }

   @PostMapping("refresh")
    public ResponseEntity<TokenResponse> refresh(@RequestBody RefreshRequest refresh) {
        return ResponseEntity.ok(authenticationService.refreshToken(refresh.refreshToken()));
   }
}
