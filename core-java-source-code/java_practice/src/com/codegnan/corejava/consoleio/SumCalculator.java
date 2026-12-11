package com.codegnan.corejava.consoleio;

import java.util.Scanner;

public class SumCalculator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter the value 1 : ");
		int num1 = scanner.nextInt();
		System.out.println("Enter Value 2 : ");
		int num2 = scanner.nextInt();
		int sum = num1 + num2;
		System.out.println("The Addition of Number1 " + num1 + "and number2 " + num2 + " is " + sum);
		scanner.close();
	}

}
