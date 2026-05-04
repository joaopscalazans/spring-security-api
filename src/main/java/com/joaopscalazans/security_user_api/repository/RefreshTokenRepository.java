package com.joaopscalazans.security_user_api.repository;

import com.joaopscalazans.security_user_api.entityjpa.RefreshToken;
import com.joaopscalazans.security_user_api.entityjpa.user.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RefreshTokenRepository extends JpaRepository<RefreshToken, Long> {

    public Optional<RefreshToken> findByToken(String token);
    public Optional<RefreshToken> findByUser(User user);
}
