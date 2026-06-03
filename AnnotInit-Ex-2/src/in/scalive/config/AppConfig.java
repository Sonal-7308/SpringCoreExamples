package in.scalive.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;

import in.scalive.beans.Student;

@Configuration
@ComponentScan(basePackages = "in.scalive.beans")
public class AppConfig {

	@Bean
	@Lazy
	public Student student() {
		Student s=new Student("Mayank",25);
		return s;
	}
}
