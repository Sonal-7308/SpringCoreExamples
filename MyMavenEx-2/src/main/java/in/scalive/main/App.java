package in.scalive.main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import in.scalive.appconfig.AppConfig;
import in.scalive.beans.Student;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
    	ApplicationContext container=new AnnotationConfigApplicationContext(AppConfig.class);
		Student s=container.getBean(Student.class);
		System.out.println("Roll="+s.getRoll());
		System.out.println("Name="+s.getName());
    }
}
