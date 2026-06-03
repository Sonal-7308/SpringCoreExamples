package in.scalive.beans;

public class LapTop {
   
	private String brand;	

	public LapTop() {
		System.out.println("LapTop bean created...");
	}

	public String getBrand() {
		return brand;
	}

	public void setBrand(String brand) {
		System.out.println("setBrand called...");
		this.brand = brand;
	}
	public boolean start() {
		System.out.println("LapTop started...");
		return true;
	}
    
}
