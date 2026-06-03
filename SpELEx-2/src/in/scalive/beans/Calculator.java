package in.scalive.beans;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Calculator {
	  @Value("#{mathobj.add(10,20)}")
	  private int sum;
	  public void show() {
		  System.out.println("Sum of 10 and 20 = "+sum);
	  }
}
