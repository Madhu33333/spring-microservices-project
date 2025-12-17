package com.ecommerce.user.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ecommerce.user.dto.UserDTO;
import com.ecommerce.user.factory.UserFactory;
import com.ecommerce.user.mapper.UserMapper;
import com.ecommerce.user.model.User;
import com.ecommerce.user.model.UserStatus;
import com.ecommerce.user.repository.UserRepository;
import com.ecommerce.user.strategy.PasswordEncryptionStrategy;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class UserService {
	
	    private final UserRepository userRepository;
	    private final UserMapper userMapper;
	    private final PasswordEncryptionStrategy passwordEncryptionStrategy;
	    private final UserFactory userFactory;

	    @Autowired
	    public UserService(UserRepository userRepository, 
	                      UserMapper userMapper,
	                      PasswordEncryptionStrategy passwordEncryptionStrategy,
	                      UserFactory userFactory) {
	        this.userRepository = userRepository;
	        this.userMapper = userMapper;
	        this.passwordEncryptionStrategy = passwordEncryptionStrategy;
	        this.userFactory = userFactory;
	    }
	    
	    public UserDTO createUser(UserDTO userDTO, String password) {
	        if (userRepository.existsByUsername(userDTO.getUsername())) {
	            throw new RuntimeException("Username already exists");
	        }
	        if (userRepository.existsByEmail(userDTO.getEmail())) {
	            throw new RuntimeException("Email already exists");
	        }

	        User user = userFactory.createUser(
	            userDTO.getUsername(),
	            userDTO.getEmail(),
	            passwordEncryptionStrategy.encrypt(password),
	            userDTO.getRole()
	        );
	        user.setFirstName(userDTO.getFirstName());
	        user.setLastName(userDTO.getLastName());
	        user.setPhoneNumber(userDTO.getPhoneNumber());
	        user.setAddress(userDTO.getAddress());

	        User savedUser = userRepository.save(user);
	        return userMapper.toDTO(savedUser);
	    }

	    public UserDTO getUserById(Long id) {
	    	User user = userRepository.findById(id)
	                .orElseThrow(() -> new RuntimeException("User not found"));
	        return userMapper.toDTO(user);
	    }

	    public UserDTO getUserByUsername(String username) {
	        User user = userRepository.findByUsername(username)
	                .orElseThrow(() -> new RuntimeException("User not found"));
	        return userMapper.toDTO(user);
	    }

	    public List<UserDTO> getAllUsers() {
	        return userRepository.findAll().stream()
	                .map(userMapper::toDTO)
	                .collect(Collectors.toList());
	    }
	    public UserDTO updateUser(Long id, UserDTO userDTO) {
	        User user = userRepository.findById(id)
	                .orElseThrow(() -> new RuntimeException("User not found"));
	        
	        user.setFirstName(userDTO.getFirstName());
	        user.setLastName(userDTO.getLastName());
	        user.setPhoneNumber(userDTO.getPhoneNumber());
	        user.setAddress(userDTO.getAddress());
	        
	        User updatedUser = userRepository.save(user);
	        return userMapper.toDTO(updatedUser);
	    }

	    public void deleteUser(Long id) {
	        User user = userRepository.findById(id)
	                .orElseThrow(() -> new RuntimeException("User not found"));
	        user.setStatus(UserStatus.DELETED);
	        userRepository.save(user);
	    }

	    public long getActiveUserCount() {
	        return userRepository.countByStatus(UserStatus.ACTIVE);
	    }
	}


