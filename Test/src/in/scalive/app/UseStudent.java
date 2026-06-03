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
		Student s1 =(Student) container.getBean("s1");
		System.out.println(s1.getName());
		System.out.println(s1.getRoll());
		
	}
}
