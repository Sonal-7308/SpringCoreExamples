package in.scalive.app;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.xml.XmlBeanFactory;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;

import in.scalive.beans.Student;

public class UseStudent {
   public static void main(String[] args) {
	   Resource res=new ClassPathResource("/in/scalive/resources/beanconf.xml");
	   BeanFactory container=new XmlBeanFactory(res);
	   System.out.println("Container started...");
	   Student s1=container.getBean(Student.class);
	   System.out.println("Roll:"+s1.getRoll());
	   System.out.println("Name:"+s1.getName());
   }
}
