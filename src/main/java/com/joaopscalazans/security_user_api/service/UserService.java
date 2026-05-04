package com.joaopscalazans.security_user_api.service;

import com.joaopscalazans.security_user_api.dto.RegisterDTO;
import com.joaopscalazans.security_user_api.dto.UserDTO;
import com.joaopscalazans.security_user_api.entityjpa.User;
import com.joaopscalazans.security_user_api.entityjpa.UserRole;
import com.joaopscalazans.security_user_api.exception.BusinessException;
import com.joaopscalazans.security_user_api.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.function.Consumer;

@Service
public class UserService {

   private final UserRepository userRepository;
   private final PasswordEncoder passwordEncoder;

   public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
       this.userRepository = userRepository;
       this.passwordEncoder = passwordEncoder;
   }

   public User registerUser(RegisterDTO dto) {
       if(dto.username() == null || dto.password() == null) {
           throw new BusinessException("User is null");
       }
       if(userRepository.findByUsername(dto.username()).isPresent()) {
           throw new BusinessException("User is already exists");
       }
       var hash =  passwordEncoder.encode(dto.password());
       User user = new User(dto.username(), hash, dto.name(), UserRole.USER);
       return userRepository.save(user);
   }

   public UserDTO updateUser(String username,UserDTO dto) {
       User user = userRepository.findByUsername(username)
               .orElseThrow(() -> new BusinessException("User not found"));
       ifIsNotNull(user::setUsername, dto.username());
       ifIsNotNull(user::setName,dto.name());
       ifIsNotNull(user::setPhone,dto.phone());

       User userUpdated = userRepository.save(user);
       return new UserDTO(
               userUpdated.getName(),
               userUpdated.getUsername(),
               userUpdated.getPhone());
   }

   private void ifIsNotNull(Consumer<String> consumer,String value) {
       if(value != null) {
           consumer.accept(value);
       }
   }

   public UserDTO findByUsername(String username) {
       User user = userRepository.findByUsername(username)
               .orElseThrow(() -> new BusinessException("User not found"));
       return new UserDTO(
               user.getName()
               ,user.getUsername()
               ,user.getPhone());
   }

}
