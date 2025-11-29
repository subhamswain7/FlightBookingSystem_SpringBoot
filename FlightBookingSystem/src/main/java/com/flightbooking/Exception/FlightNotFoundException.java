package com.flightbooking.Exception;

public class FlightNotFoundException extends RuntimeException{
	public FlightNotFoundException(String message) {
		super(message);
	}
}
