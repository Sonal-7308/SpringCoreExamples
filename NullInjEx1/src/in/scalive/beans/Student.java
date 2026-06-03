package in.scalive.beans;

import java.util.Date;

public class Student {
	private int roll;
	private String name;
	private Date dobDate;

	public Student(int roll, String name, Date dobDate) {

		this.roll = roll;
		this.name = name;
		this.dobDate = dobDate;
	}
	public void display() {
		System.out.println("Roll="+roll);
		System.out.println("Name="+name);
		System.out.println("DOB:"+dobDate);
	}

}
