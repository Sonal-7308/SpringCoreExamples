package in.scalive.beans;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Student {
	
	@Value("${student.roll}")
	private int roll;
	
	@Value("${student.name}")
	private String name;
		
	public void display() {
		System.out.println("I am a student bean....");
		System.out.println("Roll:"+roll);
		System.out.println("Name:"+name);
	}
	
	

}
