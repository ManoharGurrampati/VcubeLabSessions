package com.exceptions;

public class VehicleRegistration {

	String msg = "failure";

	private int CustomerAge;
	private String licensceNumber;
	private String isDriverTestQualified;
	private double amount;

	public VehicleRegistration() {
		super();
	}

	public VehicleRegistration(int customerAge, String licensceNumber, String isDriverTestQualified, double amount) {
		super();
		CustomerAge = customerAge;
		this.licensceNumber = licensceNumber;
		this.isDriverTestQualified = isDriverTestQualified;
		this.amount = amount;
	}

	public int getCustomerAge() {
		return CustomerAge;
	}

	public String getLicensceNumber() {
		return licensceNumber;
	}

	public String isDriverTestQualified() {
		return isDriverTestQualified;
	}

	public double getAmount() {
		return amount;
	}

	public String setCustomerAge(int customerAge) throws InvalidAgeException {
		if (customerAge < 18) {
			throw new InvalidAgeException("Vehicle Owner Must be Above 18.");
		} else {
			this.CustomerAge = customerAge;
			msg = "success";
		}

		return msg;
	}

	public String setLicensceNumber(String licensceNumber) {
		if (licensceNumber.length() < 8 || licensceNumber == null) {
			throw new InvalidLicensceNumberException("Invalid Licensce Number!");
		} else {
			this.licensceNumber = licensceNumber;
			msg = "success";
		}
		return msg;
	}

	public String setDriverTestQualified(String isDriverTestQualified) {
		if (isDriverTestQualified == null) {
			throw new InvalidLicensceNumberException("You Must Pass The Driving Test!");
		} else {
			this.isDriverTestQualified = isDriverTestQualified;
			msg = "success";
		}
		return msg;
	}

	public String setAmount(double amount) {
		if (amount <= 1500) {
			throw new InvalidAmountException("Amount must be above 1500/-");
		} else {
			this.amount = amount;
			msg = "success";
		}
		return msg;
	}

	void display() {
		System.out.println("==================================================");
		System.out.println("Vehicle Registration Details");
		System.out.println("Customer Age : " + getCustomerAge());
		System.out.println("Customer Licensce Number : " + getLicensceNumber());
		System.out.println("Test Qualification Status : " + isDriverTestQualified());
		System.out.println("Amount Paid : " + getAmount() + "/-");
		System.out.println("==================================================");
	}

}
