package in.scalive.app;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import in.scalive.config.AppConfig;
import in.scalive.demobeans.Student;

public class UseBean {
   public static void main(String[] args) {
	   ApplicationContext container=new AnnotationConfigApplicationContext(AppConfig.class);
	   Student s1=(Student)container.getBean("student");
	   Student s2=(Student)container.getBean("student");
	   System.out.println(s1==s2);
	   System.out.println(s1.hashCode());
	   System.out.println(s2.hashCode());
	   
	   
   }
}
