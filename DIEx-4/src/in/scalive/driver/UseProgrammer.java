package in.scalive.driver;

import in.scalive.beans.LapTop;
import in.scalive.beans.Programmer;

public class UseProgrammer {
	public static void main(String[] args) {
		LapTop l1=new LapTop("Dell",16);
		Programmer p1=new Programmer(l1);
		p1.writeCode();
		System.out.println();
		LapTop l2=new LapTop("HCL",8);
		Programmer p2=new Programmer(l2);
		p2.writeCode();
		
	}

}
