package in.scalive.beans;

import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;

public class Car implements InitializingBean, DisposableBean {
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

	public void startCar() {
		System.out.println("Car started....");
	}

	public void stopCar() {
		System.out.println("Car stopped....");
	}

	@Override
	public void destroy() throws Exception {
		stopCar();

	}

	@Override
	public void afterPropertiesSet() throws Exception {
		startCar();

	}
}
