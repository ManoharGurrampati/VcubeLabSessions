package com.exceptions;

public class InvalidLicensceNumberException extends RuntimeException {

	private static final long serialVersionUID = 1L;

	InvalidLicensceNumberException() {

	}

	InvalidLicensceNumberException(String msg) {
		super(msg);
	}

}
