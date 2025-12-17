package com.ecommerce.user.mapper;

import org.springframework.stereotype.Component;

import com.ecommerce.user.dto.UserDTO;
import com.ecommerce.user.model.User;

@Component
public class UserMapper {
	
	public UserDTO toDTO(User user) {
        if (user == null) return null;
        
        return UserDTO.builder()
                .id(user.getId())
                .username(user.getUsername())
                .email(user.getEmail())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .phoneNumber(user.getPhoneNumber())
                .address(user.getAddress())
                .role(user.getRole())
                .status(user.getStatus())
                .build();
    }
	
	 public User toEntity(UserDTO dto) {
	        if (dto == null) return null;
	        
	        User user = new User();
	        user.setId(dto.getId());
	        user.setUsername(dto.getUsername());
	        user.setEmail(dto.getEmail());
	        user.setFirstName(dto.getFirstName());
	        user.setLastName(dto.getLastName());
	        user.setPhoneNumber(dto.getPhoneNumber());
	        user.setAddress(dto.getAddress());
	        user.setRole(dto.getRole());
	        user.setStatus(dto.getStatus());
	        return user;
	        
	 }
}
