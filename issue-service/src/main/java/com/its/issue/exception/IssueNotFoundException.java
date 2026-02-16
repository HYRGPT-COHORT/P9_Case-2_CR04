package com.its.issue.exception;


public class IssueNotFoundException extends RuntimeException {
	/**
	 *
	 */
	private static final long serialVersionUID = 6728304284853961769L;
 
	public IssueNotFoundException(String message) {
		super(message);
	}
	
}
