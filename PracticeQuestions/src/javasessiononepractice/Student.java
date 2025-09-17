package javasessiononepractice;

public class Student {
	
	private String name;
	private int rollNumber;
	private float marks;
	
	public void setName(String name) {
		this.name=name;
	}
	
	public String getName() {
		return name;
	}
	
	public void setRollNumber(int rollNumber) {
		this.rollNumber=rollNumber;
	}
	
	public int getRollNumber() {
		return rollNumber;
	}
	
	public void setMarks(float marks) {
		this.marks=marks;
	}
	
	public float getMarks() {
		return marks;
	}
	
	public void displayDetails() {
		System.out.println("Name of the Student:"+getName());
		System.out.println("Roll Number of the Student:"+getRollNumber());
		System.out.println("Marks of subject 'Maths':"+getMarks());
		
	}
	
	public static void main(String[] args) {
		Student s = new Student();
		s.setName("Sita");
		s.setRollNumber(1);
		s.setMarks(92);
		s.displayDetails();
		}

	
}
