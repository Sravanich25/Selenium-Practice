package javasessiononepractice;

public class Employee {
	
    String name = "Swathi";
	String id="tsn1020";
	double salary=12900.23;
	
	public void displayDetails() {
		System.out.println("Employee name:"+name);
		System.out.println("Employee id:"+id);
		System.out.println("Employee salary:"+salary);
	}
	
	public static void main(String[] args) {
		Employee e=new Employee();
		e.displayDetails();
	}

}
