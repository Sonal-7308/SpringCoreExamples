package in.scalive.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import in.scalive.beans.Car;
import in.scalive.beans.Student;

@Configuration
public class AppConfig {

	@Bean
	public Car car() {
		System.out.println("Container called car()...");
		Car car=new Car();
		return car;
	}
	@Bean
	public Student student() {
		System.out.println("Container called student()...");
		Student s=new Student();
		return s;
	}
}
