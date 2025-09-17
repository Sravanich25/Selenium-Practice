//writing a new basic java program
package variables;

import java.util.Scanner;
public class Hello {
	
	public static void main(String[] args) {
		
		int x,y;
		System.out.println("Enter x value");
		Scanner input =new Scanner(System.in);
		x = input.nextInt();
		System.out.println("Enter y vaue");
		Scanner sc = new Scanner(System.in);
		y = sc.nextInt();
		int Sum = x+y;
	 System.out.println(Sum);
	 input.close();
	 sc.close();
	 
		
		
	}

}
