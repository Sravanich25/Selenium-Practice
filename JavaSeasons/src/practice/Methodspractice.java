package practice;

import java.util.Scanner;

//Methods with no returntype and with arguments

public class Methodspractice {
	
	public void even(int n) 
	{
	
		System.out.println("Number " + n + " is a even number");
		
	}
	
	public void odd(int n) 
	{
	
			System.out.println("Number " + n + " is a odd number");	
	}
	
	public static void main(String[] args) {
 		
		System.out.println("Enter a number to find out that is even or odd");
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		Methodspractice mp = new Methodspractice();
		if(n%2==0) 
		{
			mp.even(n);
		}
		else if(n%2!=0)
		{
			mp.odd(n);
		}
		else
		{
		System.out.println("Number "  + n +  " is neither even nor odd");	
		}
		
		sc.close();
}
}
