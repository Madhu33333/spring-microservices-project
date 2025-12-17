package com.ecommerce.user.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce.user.dto.UserDTO;
import com.ecommerce.user.service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/users")
public class UserController {
	
	private final UserService userService;
	
	@Autowired
	public UserController(UserService userService) {
		this.userService = userService;

	}
	
	 @PostMapping
	    public ResponseEntity<UserDTO> createUser(@Valid @RequestBody UserDTO userDTO,
	                                               @RequestParam String password) {
	        UserDTO created = userService.createUser(userDTO, password);
	        return ResponseEntity.status(HttpStatus.CREATED).body(created);
	    }

	    @GetMapping("/{id}")
	    public ResponseEntity<UserDTO> getUserById(@PathVariable Long id) {
	        UserDTO user = userService.getUserById(id);
	        return ResponseEntity.ok(user);
	    }

	    @GetMapping("/username/{username}")
	    public ResponseEntity<UserDTO> getUserByUsername(@PathVariable String username) {
	        UserDTO user = userService.getUserByUsername(username);
	        return ResponseEntity.ok(user);
	    }

	    @GetMapping
	    public ResponseEntity<List<UserDTO>> getAllUsers() {
	        List<UserDTO> users = userService.getAllUsers();
	        return ResponseEntity.ok(users);
	    }
	    

	    @PutMapping("/{id}")
	    public ResponseEntity<UserDTO> updateUser(@PathVariable Long id,
	                                                @Valid @RequestBody UserDTO userDTO) {
	        UserDTO updated = userService.updateUser(id, userDTO);
	        return ResponseEntity.ok(updated);
	    }

	    @DeleteMapping("/{id}")
	    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
	        userService.deleteUser(id);
	        return ResponseEntity.noContent().build();
	    }

	    @GetMapping("/stats/active-count")
	    public ResponseEntity<Long> getActiveUserCount() {
	        long count = userService.getActiveUserCount();
	        return ResponseEntity.ok(count);
	    }
}
