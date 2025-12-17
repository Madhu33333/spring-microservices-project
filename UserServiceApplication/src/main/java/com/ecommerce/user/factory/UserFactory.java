package com.ecommerce.user.factory;

import org.springframework.stereotype.Component;

import com.ecommerce.user.model.User;
import com.ecommerce.user.model.UserRole;

//Factory Pattern
@Component
public class UserFactory {
	
	 public User createUser(String username, String email, String password, UserRole role) {
	        User user = new User();
	        user.setUsername(username);
	        user.setEmail(email);
	        user.setPassword(password);
	        user.setRole(role != null ? role : UserRole.CUSTOMER);
	        return user;
	    }

	 public User createAdminUser(String username, String email, String password) {
	        return createUser(username, email, password, UserRole.ADMIN);
	    }

	    public User createSellerUser(String username, String email, String password) {
	        return createUser(username, email, password, UserRole.SELLER);
	    }
}
