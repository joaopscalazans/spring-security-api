package com.joaopscalazans.security_user_api.service;

import com.joaopscalazans.security_user_api.dto.UserDTO;
import com.joaopscalazans.security_user_api.entityjpa.User;
import com.joaopscalazans.security_user_api.repository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

   private final UserRepository userRepository;
   private final PasswordEncoder passwordEncoder;

   public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
       this.userRepository = userRepository;
       this.passwordEncoder = passwordEncoder;
   }

   public User registerUser(UserDTO dto) {
       if(dto.username() == null || dto.password() == null) {
           throw new RuntimeException("User is null");
       }
       if(userRepository.findByUsername(dto.username()).isPresent()) {
           throw new RuntimeException("User is already exists");
       }
       var hash =  passwordEncoder.encode(dto.password());
       User user = new User(dto.username(), hash);
       return userRepository.save(user);
   }

}
