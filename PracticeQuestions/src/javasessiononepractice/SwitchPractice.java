package javasessiononepractice;

import java.util.Scanner;

public class SwitchPractice {

	public static void main(String[] args) {
		System.out.println(" Enter value for a and b: ");
		Scanner sc =  new Scanner(System.in);
		int a = sc.nextInt();
		int b = sc.nextInt();
		System.out.println("Enter a operator for your choice from +,-,*,/ to operate on your values entered");
		String operator = sc.next();
		switch(operator) {
		case "+":
			System.out.println("Sum of a and b is: "+(a+b));
			break;
		case "-":
			System.out.println("Subtraction of a and b is: " +(a-b));
			break;
		case "*":
			System.out.println("Multiplication of a and b is: " +(a*b));
			break;
		case "/":
			System.out.println("Division of a and b is: " +(a/b));
			default: System.out.println(" Enter a operator within the given operators");
		}
		sc.close();
		
	}
}
