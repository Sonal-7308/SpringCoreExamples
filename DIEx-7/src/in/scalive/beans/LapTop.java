package in.scalive.beans;

public class LapTop implements Computer {
	
	public LapTop(String brandName,int RamSize) {
		System.out.println("LapTop created of brand:"+brandName+" with RAM size of "+RamSize+" GB");
	}
	public boolean start() {
		System.out.println("LapTop Started");
		return true;
	}

}
