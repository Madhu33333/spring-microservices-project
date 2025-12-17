package com.ecommerce.notification.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce.notification.dto.NotificationRequest;
import com.ecommerce.notification.service.NotificationService;

@RestController
@RequestMapping
public class NotificationController {
	
	 private final NotificationService notificationService;

	    @Autowired
	    public NotificationController(NotificationService notificationService) {
	        this.notificationService = notificationService;
	    }

	    @PostMapping("/send")
	    public ResponseEntity<String> sendNotification(@RequestBody NotificationRequest request) {
	        notificationService.sendNotification(request);
	        return ResponseEntity.ok("Notification sent successfully");
	    }

}
