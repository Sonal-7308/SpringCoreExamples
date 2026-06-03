package in.scalive.app;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import in.scalive.beans.Student;

public class UseStudent {
   public static void main(String[] args) {
	   ApplicationContext container=new ClassPathXmlApplicationContext("/in/scalive/resources/beanconf.xml");
	   System.out.println("Container started...");
	   System.out.println("First Bean");
	   System.out.println("==========================");
	   Student s1=container.getBean("std1",Student.class);
	   System.out.println("Roll:"+s1.getRoll());
	   System.out.println("Name:"+s1.getName());
	   System.out.println();
	   System.out.println("Second Bean");
	   System.out.println("==========================");
	   Student s2=container.getBean("std2",Student.class);
	   System.out.println("Roll:"+s2.getRoll());
	   System.out.println("Name:"+s2.getName());
	 
	   System.out.println("Third Bean");
	   System.out.println("==========================");
	   Student s3=container.getBean("std3",Student.class);
	   System.out.println("Roll:"+s3.getRoll());
	   System.out.println("Name:"+s3.getName());
	   System.out.println(s1==s2);
	   System.out.println(s2==s3);
	   
   }
}
