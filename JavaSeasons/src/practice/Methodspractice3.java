package practice;

import java.util.Scanner;

//Methods having returntype and have arguments

   public class Methodspractice3
 {
	 public int sum(int n)
	 {
		int add = n*(n+1)/2;
		return add;
	 }
	
	public static void main(String[] args)
	{
 	Methodspractice3 mp = new Methodspractice3();
 	System.out.println("Enter a value for n");
	Scanner sc = new Scanner(System.in);
	int n = sc.nextInt();
	int res= mp.sum(n);
	System.out.println("Sum of " +n+ " digits is " +res);
	sc.close();
    }
}

