package in.scalive.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import in.scalive.beans.Car;
import in.scalive.beans.Student;

@Configuration
public class AppConfig {

	@Bean(name="car")
	public Car createACar() {
		System.out.println("Container called createACar()...");
		Car car=new Car();
		return car;
	}
	@Bean(name="student")
	public Student registerAStudent() {
		System.out.println("Container called registerAStudent()...");
		Student s=new Student();
		return s;
	}
}
