package com.joaopscalazans.security_user_api.service;

import com.joaopscalazans.security_user_api.dto.TokenResponse;
import com.joaopscalazans.security_user_api.dto.LoginRequest;
import com.joaopscalazans.security_user_api.entityjpa.RefreshToken;
import com.joaopscalazans.security_user_api.entityjpa.user.User;
import com.joaopscalazans.security_user_api.exception.BusinessException;
import com.joaopscalazans.security_user_api.repository.RefreshTokenRepository;
import com.joaopscalazans.security_user_api.repository.UserRepository;
import com.joaopscalazans.security_user_api.security.TokenService;
import com.joaopscalazans.security_user_api.security.UserDetailsImpl;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthenticationService {

    private final AuthenticationManager authenticationManager;
    private final TokenService tokenService;
    private final RefreshTokenService refreshTokenService;

    public AuthenticationService( AuthenticationManager authenticationManager,
                                  TokenService tokenService,
                                  RefreshTokenService refreshTokenService) {
        this.authenticationManager = authenticationManager;
        this.tokenService = tokenService;
        this.refreshTokenService = refreshTokenService;
    }

    public TokenResponse login(LoginRequest dto) {
        if(dto.username() == null || dto.password() == null) {
            throw new BusinessException("Invalid username or password");
        }
        try{
            UsernamePasswordAuthenticationToken usernamePassword = new UsernamePasswordAuthenticationToken(dto.username(), dto.password());
            var authenticated = authenticationManager.authenticate(usernamePassword);
            String accessToken = tokenService.generateToken(authenticated.getName());
            var refreshToken = refreshTokenService.create(authenticated.getName());
            return new TokenResponse(accessToken,refreshToken.getToken());
        }catch (Exception e){
            throw new BusinessException("Invalid username or password");
        }
    }
    public TokenResponse refreshToken(String refreshToken) {
        String username = refreshTokenService.validateToken(refreshToken);

        String newToken = tokenService.generateToken(username);

        refreshTokenService.deleteByToken(refreshToken);

        RefreshToken newRefreshToken = refreshTokenService.create(username);

        return new TokenResponse(newToken,newRefreshToken.getToken());
    }
}
