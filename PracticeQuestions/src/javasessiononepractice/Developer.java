package javasessiononepractice;

public class Developer extends Employee {
	
	public void code() {
		System.out.println("hello");
		
	}
	
	@Override
	public void displayDetails() {
		System.out.println("Employee name:"+name);
		System.out.println("Employee id:"+id);
		System.out.println("Employee salary:"+salary);
		System.out.println("Hi, I am a developer!");
	}
	
	public static void main(String[] args) {
		Employee e=new Developer();
		e.displayDetails();
	}

}
