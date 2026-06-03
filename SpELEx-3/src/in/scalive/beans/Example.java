package in.scalive.beans;

import java.util.Date;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Example {
   @Value("#{new java.util.Date()}")	
   private Date currentDate;
   
   public void printDate() {
	   System.out.println("Current Date:"+currentDate);
   }
}
