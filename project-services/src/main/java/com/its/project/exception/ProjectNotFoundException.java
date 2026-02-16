package com.its.project.exception;

public class ProjectNotFoundException extends Exception {
	private static final long serialVersionUID = 1L;

	public ProjectNotFoundException(String message) {
		super(message);
	}
}
