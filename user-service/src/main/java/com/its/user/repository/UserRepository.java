package com.its.user.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.its.user.entity.User;
 
public interface UserRepository extends JpaRepository<User,Integer>{
 
	Optional<User> findByUserId(int id);
	Optional<User> findByEmail(String email);
	Optional<User> findByEmailAndPassword(String email, String password);
 
}
