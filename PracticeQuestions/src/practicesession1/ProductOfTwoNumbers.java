package practicesession1;

import java.util.Scanner;

public class ProductOfTwoNumbers {
	
	public static void main(String[] args) {
		
		System.out.println("Enter a value for m:");
		Scanner sc = new Scanner(System.in);
		int m= sc.nextInt();
		System.out.println("Enter a value for n:");
		int n= sc.nextInt();
		int product = m*n;
		System.out.println("Product of m and n is:"+product);
		sc.close();
		}

}
