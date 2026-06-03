package in.scalive.app;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import in.scalive.beans.Customer;

public class UseBeans {
   public static void main(String[] args) {
	   ApplicationContext container=new ClassPathXmlApplicationContext("/in/scalive/resources/beanconf.xml");
	   System.out.println("Container started...");
	   Customer c=container.getBean(Customer.class);
	   System.out.println("Customer's name:"+c.getName());
	   System.out.println("Customer's Acct No:"+c.getAcct().getAcctId());
	   System.out.println("Customer's balance:"+c.getAcct().getBalance());
   }
}
