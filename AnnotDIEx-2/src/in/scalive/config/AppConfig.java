package in.scalive.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

import in.scalive.beans.Car;
import in.scalive.beans.Person;

@Configuration
@ComponentScan(basePackages = "in.scalive.beans")
public class AppConfig {

	@Bean
	public Car car() {
		System.out.println("car() method called");
		Car c=new Car("Ferrari");
		return c;
	}
	@Bean
	public Person person(Car c) {
		Person p=new Person("Anuj", c);
		return p;
	}
}
