package in.scalive.beans;

import java.security.KeyStore.PrivateKeyEntry;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Calculator {
	  @Value("#{T(java.lang.Math).PI}")
	  private double x;
	  
	  @Value("#{T(java.lang.Math).random()}")
	  private double y;
	  public void show() {
		  System.out.println("x="+x);
		  System.out.println("y="+y);
	  }
}
