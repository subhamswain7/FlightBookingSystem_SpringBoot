package com.flightbooking.Exception;

public class PassangerNotFoundException extends RuntimeException{
	public PassangerNotFoundException(String message) {
		super(message);
	}
}
