package in.scalive.beans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Person {
	private String name;
	private Car car;
	
	
    @Autowired
	public Person(@Value("Anuj") String name,@Qualifier("car1") Car c) {
		this.car=c;
		this.name=name;
		System.out.println("Person bean created using double param constructor");
	
	}
	public void setName(String name) {		
		this.name = name;
	}

	
	

	public void display() {
		System.out.println("Name of person:"+name);
		System.out.println("Name of person's car:"+car.getCarName());
	}
	
	

}
