package in.scalive.beans;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;

public class Car  {
	private String model;
	public Car() {
		System.out.println("Car bean created...");
	}

	public void setModel(String model) {
		this.model = model;
		System.out.println("setModel called...");
	}

	public void drive() {
		System.out.println("Car is getting driven...");
	}
    @PostConstruct
	public void startCar() {
		System.out.println("Car started....");
	}
    @PostConstruct
    public void applyGears() {
    	System.out.println("Gears applied....");
    }
    @PreDestroy
	public void stopCar() {
		System.out.println("Car stopped....");
	}

	
}
