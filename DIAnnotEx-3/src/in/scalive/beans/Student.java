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
	public void initializeRoll(int roll) {
		this.roll = roll;
		System.out.println("initializeRoll called...");
	}

	public String getName() {
		return name;
	}
	@Value("Arjun")
	public void initializeName(String name) {
		this.name = name;
		System.out.println("initializeName called...");
	}

	public void display() {
		System.out.println("I am a student bean....");
		System.out.println("Roll:"+roll);
		System.out.println("Name:"+name);
	}
	
	

}
