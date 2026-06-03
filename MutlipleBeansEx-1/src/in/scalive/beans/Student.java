package in.scalive.beans;

public class Student {
	private int roll;
	private String name;
	public Student(int roll,String name) {
		System.out.println("Creating Student Bean....");
		this.roll=roll;
		this.name=name;
	}
	
	public void display() {
		System.out.println("Roll="+roll);
		System.out.println("Name="+name);
	}
	
	

}
