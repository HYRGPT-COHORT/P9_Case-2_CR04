package com.its.user.dto;

public class UserDetailsDTO {
	private int userId;
	private String email;
	private String name;
	private String role;
	private String profile;
	public int getUserId() {
		return userId;
	}
	public void setUserId(int userId) {
		this.userId = userId;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}
	@Override
	public String toString() {
		return "UserDetailsDTO [userId=" + userId + ", email=" + email + ", name=" + name + ", role=" + role +", profile="+ profile + "]";
	}
	public UserDetailsDTO(int userId, String email, String name, String role ,String profile) {
		super();
		this.userId = userId;
		this.email = email;
		this.name = name;
		this.role = role;
		this.profile=profile;
	}
	public UserDetailsDTO() {
		super();
	}
	public String getProfile() {
		return profile;
	}
	public void setProfile(String profile) {
		this.profile = profile;
	}
	
}