package com.joaopscalazans.security_user_api.service;

import com.joaopscalazans.security_user_api.dto.UserDTO;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;

@Service
public class AuthenticationService {

    private final AuthenticationManager authenticationManager;

    public AuthenticationService( AuthenticationManager authenticationManager) {
        this.authenticationManager = authenticationManager;
    }

    public String login(UserDTO dto) {
        if(dto.username() == null || dto.password() == null) {
            throw new RuntimeException("Invalid username or password");
        }
        try{
            UsernamePasswordAuthenticationToken usernamePassword = new UsernamePasswordAuthenticationToken(dto.username(), dto.password());
            authenticationManager.authenticate(usernamePassword);
            return "ok";
        }catch (Exception e){
            throw new RuntimeException("Invalid username or password");
        }
    }
}
