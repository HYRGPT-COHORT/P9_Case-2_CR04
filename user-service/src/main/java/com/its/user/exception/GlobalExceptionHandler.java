package com.its.user.exception;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.HttpMediaTypeNotSupportedException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import io.swagger.v3.oas.annotations.Hidden;
@Hidden
@RestControllerAdvice
public class GlobalExceptionHandler {
 
	// 1 custom exceptions
	@ExceptionHandler(UserAlreadyExistsException.class)
	public ResponseEntity<Object> handleUserAlreadyExists(UserAlreadyExistsException ex) {
		return buildResponse(HttpStatus.CONFLICT, ex.getMessage());
	}
 
	@ExceptionHandler(UnauthorisedAccessException.class)
	public ResponseEntity<Object> handleUnauthorised(UnauthorisedAccessException ex) {
	    return buildResponse(HttpStatus.FORBIDDEN, ex.getMessage());
	}
 
	@ExceptionHandler(UserNotFoundException.class)
	public ResponseEntity<Object> handleNoUser(UserNotFoundException ex) {
		return buildResponse(HttpStatus.NOT_FOUND, ex.getMessage());
	}
 
	
	// 2 common exceptions
 
	@ExceptionHandler(NoResourceFoundException.class)
	public ResponseEntity<Object> handleNoResourceFound(NoResourceFoundException ex) {
		return buildResponse(HttpStatus.NOT_FOUND, "something went wrong... the requested url was not found");
	}
 
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<Object> handleValidationErrors(MethodArgumentNotValidException ex) {
 
		StringBuilder errorMessage = new StringBuilder();
 
		for (FieldError error : ex.getBindingResult().getFieldErrors()) {
			errorMessage.append(error.getField()).append(": ").append(error.getDefaultMessage()).append("; ");
		}
 
		return buildResponse(HttpStatus.BAD_REQUEST, errorMessage.toString());
	}
 
	@ExceptionHandler(HttpRequestMethodNotSupportedException.class)
	public ResponseEntity<Object> handleMethodNotAllowed(HttpRequestMethodNotSupportedException ex) {
		return buildResponse(HttpStatus.METHOD_NOT_ALLOWED, "HTTP method not supported for this endpoint.");
	}
 
	@ExceptionHandler(HttpMediaTypeNotSupportedException.class)
	public ResponseEntity<Object> handleMediaTypeNotSupported(HttpMediaTypeNotSupportedException ex) {
		return buildResponse(HttpStatus.UNSUPPORTED_MEDIA_TYPE, "Unsupported media type. Please use application/json.");
	}
 
	@ExceptionHandler(Exception.class)
	public ResponseEntity<Object> handleGenericException(Exception ex) {
		return buildResponse(HttpStatus.INTERNAL_SERVER_ERROR, "An unexpected error occurred.");
	}
 
	private ResponseEntity<Object> buildResponse(HttpStatus status, String message) {
 
		Map<String, Object> body = new LinkedHashMap<>();
		body.put("timestamp", LocalDateTime.now());
		body.put("status", status.value());
		body.put("error", status.getReasonPhrase());
		body.put("message", message);
 
		return new ResponseEntity<>(body, status);
	}
}
 
