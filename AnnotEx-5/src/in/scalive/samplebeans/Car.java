package in.scalive.samplebeans;

import org.springframework.stereotype.Component;

@Component("vehicle")
public class Car {
    public Car() {
    	System.out.println("Car bean created....");
    }
    public void display() {
		System.out.println("I am a car bean....");
	}
}
