package practice;

import java.util.Scanner;

//Methods with returntype and no arguments

   public class Methodspractice2
   {
	 public int sum()
	 {
		System.out.println("Enter a value for n");
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int add = n*(n+1)/2;
		sc.close();
		return add;
		
	 }
	
	 	
	public static void main(String[] args) {
 	Methodspractice2 mp = new Methodspractice2();
	int res = mp.sum();
	System.out.println("The Sum is " +res);
}
   }

