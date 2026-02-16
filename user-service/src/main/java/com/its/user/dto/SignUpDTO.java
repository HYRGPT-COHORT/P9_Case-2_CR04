package com.its.user.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
 
public class SignUpDTO {
 
    @NotBlank(message = "email is required")
    @Email(message = "email must be a valid email address")
    @Pattern(
        regexp = "^[A-Za-z][A-Za-z0-9._%+-]*@[A-Za-z0-9-]+(\\.[A-Za-z0-9-]+)+$",
        message = "email must start with a letter and be a valid address"
    )
    @Schema(example = "ravali@example.com")
    private String email;
 
    @NotBlank(message = "name is required")
    private String name;
 
    @NotBlank(message = "password is required")
    @Size(min = 8, max = 72, message = "password must be 8 to 72 characters")
    private String password;
 
    @NotBlank(message = "role is required")
    @Pattern(regexp = "^(project-owner|assignee)$", message = "role must be project-owner or assignee")
    private String role;
 
    private String profile;
 
    public SignUpDTO() { }
 
    public SignUpDTO(String email, String name, String password, String role, String profile) {
        this.email = email;
        this.name = name;
        this.password = password;
        this.role = role;
        this.profile = profile;
    }
 
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
 
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
 
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
 
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
 
    public String getProfile() { return profile; }
    public void setProfile(String profile) { this.profile = profile; }
}
