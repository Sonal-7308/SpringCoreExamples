package in.scalive.beans;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Student {
	@Value("101")
	private int roll;
	
	@Value("Arjun")
	private String name;
	public Student() {
		System.out.println("Student bean created...");
	}
	
	public int getRoll() {
		return roll;
	}

	public void setRoll(int roll) {
		this.roll = roll;
		System.out.println("setRoll called...");
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
		System.out.println("setName called...");
	}

	public void display() {
		System.out.println("I am a student bean....");
		System.out.println("Roll:"+roll);
		System.out.println("Name:"+name);
	}
	
	

}
