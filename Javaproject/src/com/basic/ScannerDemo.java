package com.basic;

import java.util.Scanner;

public class ScannerDemo {
public static void main(String[] args) {
	System.out.println("Enter your choice");
	
	System.out.println("1.Name");
	System.out.println("2.Age");
	System.out.println("3.Salary");
	System.out.println("4.Display");	
	System.out.println("EXit");
	
	Scanner sc = new Scanner(System.in);
	int choice = sc.nextInt();
	switch(choice) {
	case 1: 
		System.out.println("Enter your name");
		String name = sc.nextLine();
		System.out.println(name);
		break;
		
	case 2: 
		System.out.println("Enter your age ");
		int age = sc.nextInt();
		System.out.println(age);
		break;
	case 3: 
		System.out.println("Enter your salary");
		double salary = sc.nextDouble();
		System.out.println(salary);
		break;
	case 4: 
		System.out.println(name + age + salary);
		break;
	case 5: 
		System.out.println("Exiting program ");
		System.exit();
		break;
	
	
	}
    
	
	/*Scanner sc = new Scanner(System.in);
	System.out.println("Enter your name");
	String name = sc.nextLine();
	System.out.println("enter your age");
	int age = sc.nextInt();
	System.out.println("enter your salary ");
	double salary = sc.nextDouble();
	System.out.println("My name is " + name);
	System.out.println("My age is "  + age);
	System.out.println("My salary is  " + salary);
	
}
;
}*/
