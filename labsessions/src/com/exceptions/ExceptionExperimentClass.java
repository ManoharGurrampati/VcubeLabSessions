package com.exceptions;

public class ExceptionExperimentClass {

	public static void main(String[] args) throws InvalidAgeException {
		CustomException obj = new CustomException();

//		Leads to graceful termination beacuse we handled the exception with try-catch block.
//		try {
//			obj.setAge(0);
//		} catch (InvalidAgeException e) {
//			e.getMessage();
//		}

//		Leads to abnormal termination, and triggers parametrized constructors.
		obj.setAge(0);

//		Leads to graceful termination beacuse we handled the exception with try-catch block.
		try {
			obj.setAmount(-100);
		} catch (InvalidAmountException e) {
			System.out.println("Deposit Valid Amount!");
		}

//		Controlled access -> instead of assigning the null value to the name variable, prevents instance from being in invalid state.  
		obj.setName(null);

		System.out.println(obj.getName());
		System.out.println(obj.getAge());
		System.out.println(obj.getAmount());
	}

}
