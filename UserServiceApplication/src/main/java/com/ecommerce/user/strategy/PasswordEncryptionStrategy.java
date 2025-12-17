package com.ecommerce.user.strategy;


//Strategy Design pattern
public interface PasswordEncryptionStrategy {
	
	String encrypt(String password);
    boolean matches(String rawPassword, String encodedPassword);


}
