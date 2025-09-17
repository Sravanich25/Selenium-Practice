package polymorphism;

public class Assignment {
	
	public void aadharCard(String pan) {
          System.out.print("Your Aadhar card number is: ");
          getAadhar();
	}
	
	public void aadharCard(String pan, String vId) {
		System.out.print("Your Aadhar card number is: ");
		getAadhar();
	}
	
	public void aadharCard(String pan, String vId, String passport) {
		System.out.print("Your Aadhar card number is: ");
		getAadhar();
	}
	
	public void getAadhar() {
		System.out.print((int)(Math.random()*10000)+" ");
		System.out.print((int)(Math.random()*10000)+" ");
		System.out.print((int)(Math.random()*10000)+" ");
	}
}
