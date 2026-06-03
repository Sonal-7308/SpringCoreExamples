package in.scalive.beans;

import org.springframework.stereotype.Component;

@Component("mathobj")
public class MyMath {
   public int add(int a,int b) {
	   return a+b;
   }
}
