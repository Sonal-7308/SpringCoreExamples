package in.scalive.app;

import org.springframework.context.support.AbstractApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import in.scalive.beans.Car;

public class UseBean {
   public static void main(String[] args) {
	   AbstractApplicationContext container=new ClassPathXmlApplicationContext("/in/scalive/resources/beanconf.xml");
	   Car c=container.getBean(Car.class);
	   c.drive();
	   c.stopCar();
	   c.stopCar();
	   container.close();
	   
	   
   }
}