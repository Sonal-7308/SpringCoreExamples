package in.scalive.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

import in.scalive.beans.Student;

@Configuration
@ComponentScan(basePackages = "in.scalive.beans")
public class AppConfig {

	@Bean(name="s1")
	public Student student1() {
		Student st1=new Student(10,"Ajit");
		return st1;
	}
	@Bean(name="s2")
	public Student student2() {
		Student st2=new Student(20,"Sumit");
		return st2;
	}
}
