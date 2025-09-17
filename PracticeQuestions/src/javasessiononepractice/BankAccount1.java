package javasessiononepractice;

import java.util.Scanner;

public class BankAccount1 {

	private float balance=129;
	private long accountNumber;
	
	public void deposit(int amount) {
		balance = balance +amount;
		System.out.println("Balance available after deposit:" + balance);
	}
	
	public void withdraw(int withdrawAmount) {
		if(balance<500) {
			System.out.println("Account has minimum balance and you cannot withdraw the amount");
		}
		else {
			balance = balance-withdrawAmount;
			System.out.println("Balance avaiable after withdrawn:"+balance);
		}
	}
	
	public void remainingBalance() {
		System.out.println("Balance in the account:" +balance);
	}
	
	public void setaccountNumber(long accountNumber ) {
		this.accountNumber=accountNumber;
	}
	
	public long getaccountNumber()
	{
		return accountNumber;
	}
	public static void main(String[] args) {
		
		BankAccount1 b=new BankAccount1();
		System.out.println("Enter account number:");
		Scanner sc= new Scanner(System.in);
		b.setaccountNumber(sc.nextLong());
		
		if(b.getaccountNumber()==12345678)
		{
			System.out.println("Entered bank number is correct");
			b.withdraw(5000);
			b.remainingBalance();
//			b.deposit(10000);
//			b.withdraw(5000);
		}
		else {
			System.out.println("Entered bank number is wrong. Please recheck");
		}
		sc.close();
		
		
	}

	}
