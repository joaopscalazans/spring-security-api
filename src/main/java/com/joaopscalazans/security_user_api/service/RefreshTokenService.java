package com.joaopscalazans.security_user_api.service;

import com.joaopscalazans.security_user_api.entityjpa.RefreshToken;
import com.joaopscalazans.security_user_api.entityjpa.user.User;
import com.joaopscalazans.security_user_api.exception.BusinessException;
import com.joaopscalazans.security_user_api.repository.RefreshTokenRepository;
import com.joaopscalazans.security_user_api.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Optional;
import java.util.UUID;

@Service
@Transactional
public class RefreshTokenService {

    private final RefreshTokenRepository refreshTokenRepository;
    private final UserRepository userRepository;

    public RefreshTokenService(RefreshTokenRepository refreshTokenRepository
    , UserRepository userRepository) {
        this.refreshTokenRepository = refreshTokenRepository;
        this.userRepository = userRepository;
    }

    public RefreshToken create(String username) {
        String token = UUID.randomUUID().toString();

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new BusinessException("User not Found"));

        refreshTokenRepository.findByUser(user)
                .ifPresent(rt -> {
                    refreshTokenRepository.delete(rt);
                    refreshTokenRepository.flush();
                });

        RefreshToken refreshToken = new RefreshToken(
                token,
                user,
                Instant.now().plus(7, ChronoUnit.DAYS)
        );

        return refreshTokenRepository.save(refreshToken);
    }
    public String validateToken(String token) {
        RefreshToken refreshToken = refreshTokenRepository.findByToken(token)
                .orElseThrow(() -> new BusinessException("Refresh token not found"));
        if(refreshToken.getExpiredAt().isBefore(Instant.now())) {
            throw new BusinessException("Token expired");
        }
        return refreshToken.getUser().getUsername();
    }
    public void deleteByToken(String token) {
        RefreshToken refreshToken = refreshTokenRepository.findByToken(token)
                .orElseThrow(() -> new BusinessException("Refresh token not found"));

        refreshTokenRepository.delete(refreshToken);
    }
}

