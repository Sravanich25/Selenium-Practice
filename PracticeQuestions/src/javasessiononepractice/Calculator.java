package javasessiononepractice;

public class Calculator {
	
	public void add(int a, int b) {
		int Sum = a+b;
		System.out.println("Sum is: " +Sum);
	}
  public double add( double a, double b) {
	  double Sum = a+b;
	  return Sum;
	}
  public void add(int a, int b, int c) {
		int Sum=a+b+c;
		System.out.println("Sum is: "+Sum);
	}

  public static void main(String[] args) {
	  
	  Calculator c=new Calculator();
	 System.out.println("Sum is: " +c.add(19.67, 10));
	 c.add(100101, 1212);
	 c.add(1212, 2112, 21);
	 
  }


}

