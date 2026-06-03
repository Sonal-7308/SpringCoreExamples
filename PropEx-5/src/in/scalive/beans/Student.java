package in.scalive.beans;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Student {
		
	private int roll;	
	private String name;
	private List<String>subjectList;
	
	public Student(@Value("${student.roll}") int roll,@Value("${student.name:guest}") String name,@Value("${student.subjects}") List<String>subjectList) {
		this.roll=roll;
		this.name=name;
		this.subjectList=subjectList;
		System.out.println("subjectList class name:"+this.subjectList.getClass().getName());
	}
	public void display() {
		System.out.println("I am a student bean....");
		System.out.println("Roll:"+roll);
		System.out.println("Name:"+name);
		System.out.println("Subjects:"+subjectList);
	}
	
	

}
