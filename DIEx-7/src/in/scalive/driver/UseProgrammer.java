package in.scalive.driver;

import in.scalive.beans.DeskTop;
import in.scalive.beans.LapTop;
import in.scalive.beans.Programmer;

public class UseProgrammer {
	public static void main(String[] args) {
		LapTop l1=new LapTop("Dell",16);
		Programmer p1=new Programmer();
		p1.setCp(l1);
		p1.writeCode();
		System.out.println();
		
		DeskTop d1=new DeskTop("Lennovo", 32);
		Programmer p2=new Programmer();
		p2.setCp(d1);
		p2.writeCode();
		
	}

}
