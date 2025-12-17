package com.ecommerce.notification.service;

import org.springframework.stereotype.Service;

import com.ecommerce.notification.dto.NotificationRequest;

@Service
public class NotificationService {
	
	 public void sendNotification(NotificationRequest request) {
	        System.out.println("Sending " + request.getType() + " notification to user " + 
	                          request.getUserId() + ": " + request.getMessage());
	        // In real implementation, integrate with email/SMS/push notification services
	    }

}
