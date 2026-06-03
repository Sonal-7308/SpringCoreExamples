package in.scalive.app;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import in.scalive.beans.Student;
import in.scalive.config.AppConfig;

public class UseBean {
   public static void main(String[] args) {
	   ApplicationContext container=new AnnotationConfigApplicationContext(AppConfig.class);
 	   System.out.println("Container started...");
	   Student s1=(Student)container.getBean("s1");
	   Student s2=(Student)container.getBean("s2");
	   s1.display();
	   s2.display();
	   System.out.println(s1==s2);
	   
	   
   }
}
