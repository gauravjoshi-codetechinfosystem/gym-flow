package com.gymflow.GymFlow.exception;

public class PaymentNotFoundException extends RuntimeException{

	public PaymentNotFoundException(String message) {
		super(message);
	}
}
