package com.exceptions;

import java.util.Scanner;

public class VehicleRegistrationHelperClass {

	public static void main(String[] args) {

		VehicleRegistration account = new VehicleRegistration();

		String msg = null;

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your Age : ");
		int age = sc.nextInt();

		try {
			msg = account.setCustomerAge(age);
			if (msg.equals("success")) {
				sc.nextLine();
				System.out.println("Enter your licensce number : ");
				String licensceNum = sc.nextLine();

				try {
					msg = account.setLicensceNumber(licensceNum);
					if (msg.equals("success")) {
						System.out.println("Did Your Qualified Your Driving Test?");
						String isQualified = sc.nextLine();

						try {
							msg = account.setDriverTestQualified(isQualified);
							if (msg.equals("success")) {
								System.out.println("Enter Your Amount : ");
								double amt = sc.nextDouble();

								try {
									msg = account.setAmount(amt);
									if (msg.equals("success")) {
										account.display();
									}
								} catch (InvalidAmountException e) {
									System.out.println(e.getMessage());
								}
							}
						} catch (DrivingTestNotQualificationException e) {
							System.out.println(e.getMessage());
						}
					}
				} catch (InvalidLicensceNumberException e) {
					System.out.println(e.getMessage());
				}

			}
		} catch (InvalidAgeException e) {
			System.out.println(e.getMessage());
		}

		sc.close();

	}

}
