package in.scalive.app;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import in.scalive.beans.Calculator;
import in.scalive.beans.Student;
import in.scalive.config.AppConfig;

public class UseBean {
   public static void main(String[] args) {
	   ApplicationContext container=new AnnotationConfigApplicationContext(AppConfig.class);
 	   Calculator c=container.getBean(Calculator.class);
	   c.show();
	   
   }
}
