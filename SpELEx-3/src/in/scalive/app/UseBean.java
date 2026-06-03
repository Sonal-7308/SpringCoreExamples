package in.scalive.app;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import in.scalive.beans.Example;
import in.scalive.config.AppConfig;

public class UseBean {
   public static void main(String[] args) {
	   ApplicationContext container=new AnnotationConfigApplicationContext(AppConfig.class);
 	   Example ex=(Example)container.getBean(Example.class);
 	   ex.printDate();
	   
   }
}
