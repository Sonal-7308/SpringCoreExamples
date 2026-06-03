package in.scalive.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

import in.scalive.beans.Car;

@Configuration
@ComponentScan(basePackages = "in.scalive.beans")
public class AppConfig {

	@Bean	
	public Car car1() {
		Car car=new Car("BMW");
		return car;
		
	}

	@Bean
	@Primary
	public Car car2() {
		Car car=new Car("Audi");
		return car;
		
	}

	@Bean	
	public Car car3() {
		Car car=new Car("Mercedes");
		return car;
		
	}
}
