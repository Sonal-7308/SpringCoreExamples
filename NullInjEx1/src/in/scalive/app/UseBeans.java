package in.scalive.app;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import in.scalive.beans.Student;

public class UseBeans {
   public static void main(String[] args) {
	   ApplicationContext container=new ClassPathXmlApplicationContext("/in/scalive/resources/beanconf.xml");
	   Student student1=container.getBean("s1",Student.class);
	   student1.display();
	   Student student2=container.getBean("s2",Student.class);
	   student2.display();
	   
   }
}
