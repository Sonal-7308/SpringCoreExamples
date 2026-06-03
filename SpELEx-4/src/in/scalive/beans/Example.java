package in.scalive.beans;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Example {
  
   @Value("#{new java.util.Random().nextInt(100)}")
   private int randNum;
   
   public void printNum() {
	   System.out.println("Random num:"+randNum);
   }
}
