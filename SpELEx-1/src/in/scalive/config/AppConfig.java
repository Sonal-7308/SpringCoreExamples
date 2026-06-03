package in.scalive.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

import in.scalive.beans.Student;

@Configuration
@ComponentScan(basePackages = "in.scalive.beans")
public class AppConfig {

	
}
