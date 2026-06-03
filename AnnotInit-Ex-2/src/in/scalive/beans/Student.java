package in.scalive.beans;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;


public class Student {
	
	private String name;
	private int roll;
	
	
	public Student(String name, int roll) {
		System.out.println("Student bean created...");
		this.name = name;
		this.roll = roll;
	}
	public String getName() {
		return name;
	}
    @Value("Mayank")
	public void setName(String name) {
		this.name = name;
	}

	public int getRoll() {
		return roll;
	}
    @Value("10")
	public void setRoll(int roll) {
		this.roll = roll;
	}

	public void display() {
		System.out.println("Name:"+name);
		System.out.println("Roll:"+roll);
	}
	
	

}
