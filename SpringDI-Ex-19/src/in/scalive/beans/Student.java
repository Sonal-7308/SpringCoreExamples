package in.scalive.beans;

public class Student {
	private int roll;

	public Student(int roll) {
		this.roll = roll;
		System.out.println("Student obj created using int parameter const");
	}

	public int getRoll() {
		return roll;
	}

	public void setRoll(int roll) {
		this.roll = roll;
	}

}
