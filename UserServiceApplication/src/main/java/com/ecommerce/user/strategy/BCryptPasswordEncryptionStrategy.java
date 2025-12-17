package com.ecommerce.user.strategy;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class BCryptPasswordEncryptionStrategy implements PasswordEncryptionStrategy {
	
	private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

	@Override
	public String encrypt(String password) {
		// TODO Auto-generated method stub
		return encoder.encode(password);
	}

	@Override
	public boolean matches(String rawPassword, String encodedPassword) {
		// TODO Auto-generated method stub
		return encoder.matches(rawPassword, encodedPassword);
	}


}
