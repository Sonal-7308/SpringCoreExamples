package in.scalive.beans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Person {
	private String name="Amit";
	
	private Car car;
	public Person() {
		System.out.println("Person bean created...");
	
	}
	
	public void setName(String name) {
		
		this.name = name;
	}

	public Car getCar() {
		return car;
	}
	@Autowired
	public void setCar(Car car) {
		System.out.println("Car bean injected in person");
		this.car = car;
	}

	public void display() {
		System.out.println("Name of person:"+name);
		System.out.println("Name of person's car:"+car.getCarName());
	}
	
	

}
