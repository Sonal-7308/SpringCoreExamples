package in.scalive.beans;

public class Student {
	private int roll;
	private String name;

	public Student(int roll) {
		this.roll = roll;
		System.out.println("Student obj created using int parameter const");
	}

	public Student(String name) {
		this.name = name;
		System.out.println("Student obj created using str parameter const");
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
