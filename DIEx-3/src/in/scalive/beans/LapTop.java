package in.scalive.beans;

public class LapTop {
	
	public LapTop(String brandName) {
		System.out.println("LapTop created of brand:"+brandName);
	}
	public boolean start() {
		System.out.println("LapTop Started");
		return true;
	}

}
