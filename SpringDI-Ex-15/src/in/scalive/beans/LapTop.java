package in.scalive.beans;

public class LapTop implements Computer{
   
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
	public void start() {
		System.out.println("LapTop  started...");
	}
    
}
