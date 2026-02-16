package com.its.user.service;

import java.util.List;

import com.its.user.dto.IssueDetailsDTO;
import com.its.user.dto.LoginRequestDTO;
import com.its.user.dto.SignUpDTO;
import com.its.user.dto.UserDetailsDTO;
import com.its.user.exception.UnauthorisedAccessException;
import com.its.user.exception.UserAlreadyExistsException;
import com.its.user.exception.UserNotFoundException;
 
public interface UserService {
 
	public UserDetailsDTO getById(int id) throws UserNotFoundException;
 
    UserDetailsDTO addUser(SignUpDTO signUpDetails) throws UserAlreadyExistsException;
 
    UserDetailsDTO validateUser(LoginRequestDTO loginRequest) throws UnauthorisedAccessException;
 
    List<UserDetailsDTO> getAllUserDetails();
   
	List<IssueDetailsDTO> getIssuesByUserId(int userId) throws UserNotFoundException;
	 
	List<IssueDetailsDTO> getIssuesByUserEmail(String email) throws UserNotFoundException;
}
