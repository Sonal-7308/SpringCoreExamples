package in.scalive.app;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import in.scalive.beans.Car;
import in.scalive.beans.Student;

public class UseBean {
   public static void main(String[] args) {
	   AnnotationConfigApplicationContext container=new AnnotationConfigApplicationContext();
	   container.register(Student.class);
	   container.register(Car.class);
	   container.refresh();
	   System.out.println("Container started...");
	   Student s=container.getBean(Student.class);
	   s.display();
	   Car c=container.getBean(Car.class);
	   c.display();
	   
	   
   }
}
