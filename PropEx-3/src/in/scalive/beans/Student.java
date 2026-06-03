package in.scalive.beans;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Student {
		
	private int roll;	
	private String name;
	
	public Student(@Value("${student.roll}") int roll,@Value("${student.name:guest}") String name) {
		this.roll=roll;
		this.name=name;
	}
	public void display() {
		System.out.println("I am a student bean....");
		System.out.println("Roll:"+roll);
		System.out.println("Name:"+name);
	}
	
	

}
