package javasessiononepractice;

import java.util.Scanner;

public class BankAccount {
	
	private float balance=500;
	private long accountNumber;
	
	public void deposit(int amount) {
		balance = balance +amount;
		System.out.println("Balance available after deposit:" + balance);
	}
	
	public void withdraw(int withdrawAmount) {
	balance = balance-withdrawAmount;
	System.out.println("Balance avaiable after withdrawn:"+balance);
	}
	
	public void remainingBalance() {
		System.out.println("Balance in the account:" +balance);
	}
	
	
	public static void main(String[] args) {
		
		BankAccount b=new BankAccount();
		System.out.println("Enter account number:");
		Scanner sc= new Scanner(System.in);
		b.accountNumber= sc.nextLong();
		if(b.accountNumber==12345678)
		{
			System.out.println("Entered bank number is correct");
			b.remainingBalance();
			b.deposit(10000);
			b.withdraw(5000);
		}
		else {
			System.out.println("Entered bank number is wrong. Please recheck");
		}
		sc.close();
		
	}
	

	
}
