package in.scalive.beans;

import java.util.Arrays;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Student {
		
	private int roll;	
	private String name;
	private String[] subjects;
	
	public Student(@Value("${student.roll}") int roll,@Value("${student.name:guest}") String name,@Value("${student.subjects}") String [] subjects) {
		this.roll=roll;
		this.name=name;
		this.subjects=subjects;
	}
	public void display() {
		System.out.println("I am a student bean....");
		System.out.println("Roll:"+roll);
		System.out.println("Name:"+name);
		System.out.println("Subjects"+Arrays.toString(subjects));
	}
	
	

}
