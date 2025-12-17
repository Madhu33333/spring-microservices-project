package com.sravya.controler;

import java.beans.JavaBean;

@JavaBean
public class EmployeeNotFoundException extends RuntimeException {
	public EmployeeNotFoundException(String message) {
		super(message);

	}
}