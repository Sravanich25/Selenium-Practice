package practicesession1;

import java.util.Scanner;

public class Compute {

	public static void main(String[] args) {
		
		System.out.println("Enter a value for n: ");
		Scanner sc = new Scanner(System.in);
		int n= sc.nextInt();
		
		System.out.printf("%d + %d%d + %d%d%d", n, n, n, n, n, n);
		sc.close();
	}
}
