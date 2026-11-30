package com.exceptions;

import java.util.Scanner;

public class UncheckedExceptionExample2 {

	Scanner sc = new Scanner(System.in);
	String stdName;
	int total, subjects, avg;

	void main() {

		System.out.println("Enter student name.!");
		stdName = sc.nextLine();

		try {
			int[] array = { 60, 35, 57 };
			for (int marks : array) {
				total += marks;
			}
			System.out.println("Enter total subjects.!");
			subjects = sc.nextInt();
			avg = total / subjects; // ArithmeticException
			System.out.println("Sum of marks of all subjects -> " + total);
			System.out.println("Total no.of subjects -> " + subjects);
			System.out.println("Avg of marks of all subjects -> " + avg);

//			Printing the marks of 5th subject of the student.
			System.out.println(array[2]); // ArrayIndexOutOfBoundsException

//			Printing the character at index 15 from the student name.
			System.out.println(stdName.charAt(stdName.length() - 1)); // StringIndexOutOfBoundsException

//			Finding the length of the student name.
			System.out.println(stdName.length()); // NullPointerException

			String marks = "100";
			array[2] = Integer.parseInt(marks);
			System.out.println("Marks for subject 3 - > " + array[2]); // NumberFormatException
		} catch (ArithmeticException | ArrayIndexOutOfBoundsException | StringIndexOutOfBoundsException
				| NullPointerException | NumberFormatException obj) {
			System.out.println(obj.getMessage());
		} catch (Exception obj) {
			System.out.println(obj.getMessage());
		}

	}

}
