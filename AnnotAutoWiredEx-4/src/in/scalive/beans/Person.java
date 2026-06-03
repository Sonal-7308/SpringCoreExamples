package in.scalive.beans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Person {
	private String name="Amit";

	private final Car car;
	@Autowired
	public Person(Car c) {
		this.car=c;
		System.out.println("Person bean created and car injected");
	
	}
	
	public void setName(String name) {		
		this.name = name;
	}

	
	

	public void display() {
		System.out.println("Name of person:"+name);
		System.out.println("Name of person's car:"+car.getCarName());
	}
	
	

}
