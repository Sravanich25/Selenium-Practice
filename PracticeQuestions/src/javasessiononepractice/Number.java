package javasessiononepractice;
import java.util.Scanner;
public class Number {
	
	public void check(int n) {
		if(n==0) {
			System.out.println("The number entered is: "+n+ " is a zero");
		}
		else if(n>1) {
			System.out.println("The number entered is: "+n+ " is a positive value");
		}
		else {
			System.out.println("The number enetered is: "+n+ " is a negative value");
		}
	}
	
	public static void main(String[] args) {
		System.out.println("Enter a value for n:");
		Scanner sc = new Scanner(System.in);
		Number n = new Number();
		n.check(sc.nextInt());
		sc.close();
		
		
	}

}
