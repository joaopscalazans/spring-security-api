package com.joaopscalazans.security_user_api.service;

import com.joaopscalazans.security_user_api.dto.TokenJwtDTO;
import com.joaopscalazans.security_user_api.dto.LoginDTO;
import com.joaopscalazans.security_user_api.exception.BusinessException;
import com.joaopscalazans.security_user_api.security.TokenService;
import com.joaopscalazans.security_user_api.security.UserDetailsImpl;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;

@Service
public class AuthenticationService {

    private final AuthenticationManager authenticationManager;
    private final TokenService tokenService;

    public AuthenticationService( AuthenticationManager authenticationManager, TokenService tokenService) {
        this.authenticationManager = authenticationManager;
        this.tokenService = tokenService;
    }

    public TokenJwtDTO login(LoginDTO dto) {
        if(dto.username() == null || dto.password() == null) {
            throw new BusinessException("Invalid username or password");
        }
        try{
            UsernamePasswordAuthenticationToken usernamePassword = new UsernamePasswordAuthenticationToken(dto.username(), dto.password());
            var authenticated = authenticationManager.authenticate(usernamePassword);
            String token = tokenService.generateToken((UserDetailsImpl) authenticated.getPrincipal());
            return new TokenJwtDTO(token);
        }catch (Exception e){
            throw new BusinessException("Invalid username or password:");
        }
    }
}
