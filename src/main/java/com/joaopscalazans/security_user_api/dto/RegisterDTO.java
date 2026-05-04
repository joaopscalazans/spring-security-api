package com.joaopscalazans.security_user_api.dto;

import com.joaopscalazans.security_user_api.entityjpa.UserRole;

public record RegisterDTO(String name, String username, String password) {
}
