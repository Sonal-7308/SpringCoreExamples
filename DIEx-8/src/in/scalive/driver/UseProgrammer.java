package in.scalive.driver;

import in.scalive.beans.DeskTop;
import in.scalive.beans.LapTop;
import in.scalive.beans.Programmer;

public class UseProgrammer {
	public static void main(String[] args) {
		LapTop l1=new LapTop("Dell",16);
		DeskTop d1=new DeskTop("Lennovo", 32);
		Programmer p1=new Programmer(d1);
		p1.setCp(l1);
		p1.writeCode();
		
		
		
		
		
	}

}
