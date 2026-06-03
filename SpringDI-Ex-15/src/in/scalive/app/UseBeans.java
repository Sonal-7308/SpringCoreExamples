package in.scalive.app;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import in.scalive.beans.LapTop;
import in.scalive.beans.Programmer;

public class UseBeans {
   public static void main(String[] args) {
	   ApplicationContext container=new ClassPathXmlApplicationContext("/in/scalive/resources/beanconf.xml");
	   System.out.println("Container started...");
	   Programmer pr1=container.getBean("pr1",Programmer.class);
	   System.out.println("Programmer's name:"+pr1.getName());
	   System.out.println("Programmer's laptop:"+pr1.getCmp().getBrand());
	   pr1.writeCode();
	   System.out.println("============================");
	   Programmer pr2=container.getBean("pr2",Programmer.class);
	   System.out.println("Programmer's name:"+pr2.getName());
	   System.out.println("Programmer's desktop:"+pr2.getCmp().getBrand());
	   pr2.writeCode();
   }
}
