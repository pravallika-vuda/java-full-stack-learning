package com.codegnan.corejava.consoleio;

import java.util.Scanner;

public class CircleAreaCalculator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter the Radius of a circle");
		double radius = scanner.nextDouble();
		double area = 3.14 * radius * radius;
		System.out.println("Area of a Circle is : " + area);
		scanner.close();
	}

}
