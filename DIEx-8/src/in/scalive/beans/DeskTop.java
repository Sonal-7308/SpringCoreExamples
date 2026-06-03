package in.scalive.beans;

public class DeskTop implements Computer{
	
	public DeskTop(String brandName,int RamSize) {
		System.out.println("DeskTop created of brand:"+brandName+" with RAM size of "+RamSize+" GB");
	}
	public boolean start() {
		System.out.println("DeskTop Started");
		return true;
	}
}
