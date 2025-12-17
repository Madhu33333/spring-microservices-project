package com.ecommerce.user.dto;

import com.ecommerce.user.model.UserRole;
import com.ecommerce.user.model.UserStatus;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class UserDTO {
	
private Long id;
    
    @NotBlank(message = "Username is required")
    private String username;
    
    @NotBlank(message = "Email is required")
    @Email(message = "Email should be valid")
    private String email;
    
    private String firstName;
    private String lastName;
    private String phoneNumber;
    private String address;
    private UserRole role;
    private UserStatus status;
    
 // Builder Pattern
    public static UserDTOBuilder builder() {
        return new UserDTOBuilder();
    }

    public static class UserDTOBuilder {
        private UserDTO dto = new UserDTO();

        public UserDTOBuilder id(Long id) {
            dto.id = id;
            return this;
        }

        public UserDTOBuilder username(String username) {
            dto.username = username;
            return this;
        }

        public UserDTOBuilder email(String email) {
            dto.email = email;
            return this;
        }
        
        public UserDTOBuilder firstName(String firstName) {
            dto.firstName = firstName;
            return this;
        }
        

        public UserDTOBuilder lastName(String lastName) {
            dto.lastName = lastName;
            return this;
        }

        public UserDTOBuilder phoneNumber(String phoneNumber) {
            dto.phoneNumber = phoneNumber;
            return this;
        }

        public UserDTOBuilder address(String address) {
            dto.address = address;
            return this;
        }

        public UserDTOBuilder role(UserRole role) {
            dto.role = role;
            return this;
        }
        
        public UserDTOBuilder status(UserStatus status) {
            dto.status = status;
            return this;
        }

        public UserDTO build() {
            return dto;
        }
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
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


}
