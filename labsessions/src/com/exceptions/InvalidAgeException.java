package com.exceptions;

public class InvalidAgeException extends Exception {

	private static final long serialVersionUID = 1L;

	public InvalidAgeException() {

	}

	public InvalidAgeException(String msg) {
		super("Age must be > 0");
	}

}
