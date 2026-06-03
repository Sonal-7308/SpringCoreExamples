package in.scalive.driver;

import in.scalive.beans.LapTop;
import in.scalive.beans.Programmer;

public class UseProgrammer {
	public static void main(String[] args) {
		LapTop l1=new LapTop("Dell");
		Programmer p1=new Programmer(l1);
		p1.writeCode();
	}

}
