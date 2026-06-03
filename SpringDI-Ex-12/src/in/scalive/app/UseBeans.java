package in.scalive.app;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import in.scalive.beans.LapTop;
import in.scalive.beans.Programmer;

public class UseBeans {
   public static void main(String[] args) {
	   ApplicationContext container=new ClassPathXmlApplicationContext("/in/scalive/resources/beanconf.xml");
	   System.out.println("Container started...");
	   System.out.println("First Bean");
	   System.out.println("==========================");
	   LapTop obj1=container.getBean(LapTop.class);
	   System.out.println("Brand of LapTop:"+obj1.getBrand());
	   System.out.println("Second Bean");
	   System.out.println("==========================");
	   Programmer obj2=container.getBean(Programmer.class);
	   System.out.println("Name of Programmer:"+obj2.getName());
   }
}
