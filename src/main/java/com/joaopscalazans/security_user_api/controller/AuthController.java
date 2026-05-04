package com.joaopscalazans.security_user_api.controller;

import com.joaopscalazans.security_user_api.dto.RegisterDTO;
import com.joaopscalazans.security_user_api.dto.TokenJwtDTO;
import com.joaopscalazans.security_user_api.dto.LoginDTO;
import com.joaopscalazans.security_user_api.entityjpa.User;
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
    public ResponseEntity<User> register(@RequestBody RegisterDTO user) {
       return ResponseEntity.status(HttpStatus.CREATED).body(userService.registerUser(user));
   }

   @PostMapping("login")
    public ResponseEntity<TokenJwtDTO> login(@RequestBody LoginDTO user) {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(authenticationService.login(user));
   }
}
