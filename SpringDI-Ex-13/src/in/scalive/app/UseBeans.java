package in.scalive.app;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import in.scalive.beans.LapTop;
import in.scalive.beans.Programmer;

public class UseBeans {
   public static void main(String[] args) {
	   ApplicationContext container=new ClassPathXmlApplicationContext("/in/scalive/resources/beanconf.xml");
	   System.out.println("Container started...");
	   Programmer pr=container.getBean(Programmer.class);
	   System.out.println("Programmer's name:"+pr.getName());
	   System.out.println("Programmer's laptop:"+pr.getLp().getBrand());
	   pr.writeCode();
   }
}
