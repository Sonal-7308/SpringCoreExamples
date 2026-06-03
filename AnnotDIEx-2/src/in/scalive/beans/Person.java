package in.scalive.beans;

import org.springframework.stereotype.Component;

@Component
public class Person {
	private String name;
	private Car car;
	public Person(String name,Car car) {
		this.name=name;
		this.car=car;
		System.out.println("Person bean created....");
	}
	
	public void display() {
		System.out.println("Person's name:"+name);
		System.out.println("Person's car's brand:"+car.getBrand());
	}
	
	

}
