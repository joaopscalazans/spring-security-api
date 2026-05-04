package com.joaopscalazans.security_user_api.entityjpa;

import com.joaopscalazans.security_user_api.entityjpa.user.User;
import jakarta.persistence.*;

import java.time.Instant;
import java.time.LocalDateTime;

@Entity
@Table(name = "tb_refresh_token")
public class RefreshToken {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(unique = true, nullable = false)
    private String token;
    @OneToOne(optional = false)
    private User user;
    @Column(nullable = false)
    private Instant expiredAt;

    public RefreshToken(String token, User user, Instant expiredAt) {
        this.token = token;
        this.user = user;
        this.expiredAt = expiredAt;
    }
    public RefreshToken() {}

    public Long getId() {
        return id;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public User getUser() {
        return user;
    }

    public Instant getExpiredAt() {
        return expiredAt;
    }

    public void setExpiredAt(Instant expiredAt) {
        this.expiredAt = expiredAt;
    }
}
