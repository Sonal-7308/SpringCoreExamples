package in.scalive.app;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import in.scalive.config.AppConfig;
import in.scalive.demobeans.Student;
import in.scalive.samplebeans.Car;

public class UseBean {
   public static void main(String[] args) {
	   ApplicationContext container=new AnnotationConfigApplicationContext(AppConfig.class);
 	   System.out.println("Container started...");
	   Student s=container.getBean(Student.class);
	   s.display();
	   Car c=container.getBean(Car.class);
	   c.display();
	   
	   
   }
}
