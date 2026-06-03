package in.scalive.app;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import in.scalive.beans.Student;

public class UseBeans {
   public static void main(String[] args) {
	   ApplicationContext container=new ClassPathXmlApplicationContext("/in/scalive/resources/beanconf.xml");
	   Student s=container.getBean(Student.class);
	   System.out.println("Roll:"+s.getRoll());
	   System.out.println("Name:"+s.getName());
	   System.out.println("houseNo:"+s.getAddr().getHouseNo());
	   System.out.println("locality:"+s.getAddr().getLocality());
	   System.out.println("city:"+s.getAddr().getCity());
	   
   }
}
