package javasessiononepractice;

public class Manager extends Employee{
	
	String name = "Jyothi";
	String id="tsn10210";
	double salary=121900.23;
	
	public void manageTeam() {
		System.out.println("Hello Team...");
	}

	
	@Override
	public void displayDetails() {
		System.out.println("Employee name:"+name);
		System.out.println("Employee id:"+id);
		System.out.println("Employee salary:"+salary);
		System.out.println("Hi, I am a Manager!");
	}
	
	public static void main(String[] args) {
		Manager e2=new Manager();
		//Employee e2=new Manager();
		System.out.println(e2.name);
		//((Manager) e2).manageTeam();
		e2.displayDetails();
	}
}
