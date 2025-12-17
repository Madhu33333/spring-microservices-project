package com.ecommerce.user.model;

import java.time.LocalDateTime;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data

@Entity
@Table(name = "users")
public class User {
	
	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    @NotBlank
	    @Column(unique = true)
	    private String username;

	    @NotBlank
	    @Email
	    @Column(unique = true)
	    private String email;

	    @NotBlank
	    private String password;

	    private String firstName;
	    private String lastName;
	    private String phoneNumber;
	    private String address;
	    
	    @Enumerated(EnumType.STRING)
	    private UserRole role = UserRole.CUSTOMER;

	    @Enumerated(EnumType.STRING)
	    private UserStatus status = UserStatus.ACTIVE;

	    private LocalDateTime createdAt;
	    private LocalDateTime updatedAt;

	    @PrePersist
	    protected void onCreate() {
	        createdAt = LocalDateTime.now();
	        updatedAt = LocalDateTime.now();
	    }

	    @PreUpdate
	    protected void onUpdate() {
	        updatedAt = LocalDateTime.now();

}
	    // Getters and Setters
	    public Long getId() { return id; }
	    public void setId(Long id) { this.id = id; }
	    public String getUsername() { return username; }
	    public void setUsername(String username) { this.username = username; }
	    public String getEmail() { return email; }
	    public void setEmail(String email) { this.email = email; }
	    public String getPassword() { return password; }
	    public void setPassword(String password) { this.password = password; }
	    public String getFirstName() { return firstName; }
	    public void setFirstName(String firstName) { this.firstName = firstName; }
	    public String getLastName() { return lastName; }
	    public void setLastName(String lastName) { this.lastName = lastName; }
	    public String getPhoneNumber() { return phoneNumber; }
	    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
	    public String getAddress() { return address; }
	    public void setAddress(String address) { this.address = address; }
	    public UserRole getRole() { return role; }
	    public void setRole(UserRole role) { this.role = role; }
	    public UserStatus getStatus() { return status; }
	    public void setStatus(UserStatus status) { this.status = status; }
	    public LocalDateTime getCreatedAt() { return createdAt; }
	    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
	    public LocalDateTime getUpdatedAt() { return updatedAt; }
	    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
	
}
