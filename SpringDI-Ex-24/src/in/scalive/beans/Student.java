package in.scalive.beans;

public class Student {
	private int roll;
	private String name;

	public Student(int roll,String name) {
		this.roll = roll;
		this.name=name;
		System.out.println("Student obj created using int-str parameter const");
	}
	public Student(String fname,String lname) {
		this.name=fname+" "+lname;
		System.out.println("Student obj created using str-str parameter const");
	}
	

	public int getRoll() {
		return roll;
	}

	public void setRoll(int roll) {
		this.roll = roll;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

}
