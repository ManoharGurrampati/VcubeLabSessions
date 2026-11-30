package com.exceptions;

public class CustomException {

	private String name;
	private int age;
	private int amount;

	public CustomException() {
		super();
	}

	public String getName() {
		return name;
	}

	public int getAge() {
		return age;
	}

	public int getAmount() {
		return amount;
	}

	public void setName(String name) {
		if (name != null) {
			this.name = name;
		} else {
			System.out.println("Invalid Input");
		}
	}

	public void setAge(int age) throws InvalidAgeException {
		if (age <= 0) {
			throw new InvalidAgeException("Age must be > 0");
		} else {
			this.age = age;
		}
	}

	public void setAmount(int amount) {
		if (amount < 0) {
			throw new InvalidAmountException();
		} else {
			this.amount = amount;
		}
	}

}
