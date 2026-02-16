package com.its.user.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.its.user.dto.IssueDetailsDTO;
import com.its.user.dto.LoginRequestDTO;
import com.its.user.dto.SignUpDTO;
import com.its.user.dto.UserDetailsDTO;
import com.its.user.entity.User;
import com.its.user.exception.UnauthorisedAccessException;
import com.its.user.exception.UserAlreadyExistsException;
import com.its.user.exception.UserNotFoundException;
import com.its.user.fiegn.IssuesFeign;
import com.its.user.repository.UserRepository;
 
@Service
public class UserServiceImpl implements UserService{
	private UserRepository userRepository;
	private final ModelMapper modelMapper;

 
	public UserServiceImpl(UserRepository userRepository, ModelMapper modelMapper) {
		super();
		this.userRepository = userRepository;
		this.modelMapper=modelMapper;
	}
 
 
	@Override
	public UserDetailsDTO getById(int id) throws UserNotFoundException{
		Optional<User> user= userRepository.findByUserId(id);
		if(user.isPresent()) {
			User currentUser=user.get();
			UserDetailsDTO userDetails=new UserDetailsDTO(
					currentUser.getUserId(),
					currentUser.getEmail(),
					currentUser.getName(),
					currentUser.getRole(),
					currentUser.getProfile()
					);
			return userDetails;
		}
		else throw new UserNotFoundException("user not found with the given id:"+ id);
	}
	
	
	@Override
    public UserDetailsDTO addUser(SignUpDTO signUpDetails) throws UserAlreadyExistsException {
        String email = signUpDetails.getEmail();
        Optional<User> checkedInUser=userRepository.findByEmail(email);
        if (checkedInUser.isPresent()) {
            throw new UserAlreadyExistsException("User already exists with email: " + email);
 
           
        }
        User user =modelMapper.map(signUpDetails, User.class);
        
        User saved = userRepository.save(user);
        return modelMapper.map(saved, UserDetailsDTO.class);
    }
	
	
	 @Override
	    public List<UserDetailsDTO> getAllUserDetails() {
		 List<User> users = userRepository.findAll();
		    List<UserDetailsDTO> allUsers = new ArrayList<>();
 
		    for (User user : users) {
		        UserDetailsDTO dto = modelMapper.map(user,UserDetailsDTO.class);
		        allUsers.add(dto);
		    }
 
		    return allUsers;
	    }

 
 
	 @Override
	 public UserDetailsDTO validateUser(LoginRequestDTO loginRequest) throws UnauthorisedAccessException {
 
	     Optional<User> userOpt = userRepository.findByEmailAndPassword(
	             loginRequest.email(),
	             loginRequest.password()
	     );
 
	     if (userOpt.isPresent()) {
	         User user = userOpt.get();
	         
	         if(loginRequest.role().equals(user.getRole()))
	         return modelMapper.map(user, UserDetailsDTO.class);
	         else {
		         throw new UnauthorisedAccessException("Invalid credentials");
		     }
	         
	     }
	     
	      else {
	         throw new UnauthorisedAccessException("Invalid credentials");
	     }
	     
	     
	 }

	 
	 @Autowired
		private IssuesFeign issuesFeign;
	 
	 @Override
		public List<IssueDetailsDTO> getIssuesByUserId(int userId) throws UserNotFoundException{
			Optional<User> user = userRepository.findById(userId);
			if (user.isPresent()) {
				User userDetails = user.get();
				if (userDetails.getRole().equals("assignee")) {
					return issuesFeign.getAllIssuesByAssigneeId(userId);
				} else {
					return issuesFeign.getAllIssuesByOwnerId(userId);
	 
				}
				
			}
			throw new UserNotFoundException("user not found with given id: "+userId);
		}
	 
		@Override
		public List<IssueDetailsDTO> getIssuesByUserEmail(String email) throws UserNotFoundException {
			// TODO Auto-generated method stub
			Optional<User> user = userRepository.findByEmail(email);
			if (user.isPresent()) {
				User userDetails = user.get();
				if (userDetails.getRole().equals("assignee")) {
					return issuesFeign.getAllIssuesByAssigneeId(userDetails.getUserId());
				} else {
					return issuesFeign.getAllIssuesByOwnerId(userDetails.getUserId());
	 
				}
			}
			throw new UserNotFoundException("user with the given email: " + email + " not found");
		}
 
}