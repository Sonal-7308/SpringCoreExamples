package in.scalive.beans;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component

public class Student {
	private int roll;
	private String name;

	public Student() {
		System.out.println("Student bean created...");
	}

	public int getRoll() {
		return roll;
	}
    @Value("101")
	public void setRoll(int roll) {
		System.out.println("setRoll called...");
		this.roll = roll;
	}

	public String getName() {
		return name;
	}
    @Value("Manish")
	public void setName(String name) {
		System.out.println("setName called...");
		this.name = name;
	}

}
