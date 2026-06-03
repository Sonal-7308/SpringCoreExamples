package in.scalive.beans;

public class DeskTop implements Computer{
	private String brand;	

	public DeskTop() {
		System.out.println("DeskTop bean created...");
	}

	public String getBrand() {
		return brand;
	}

	public void setBrand(String brand) {
		System.out.println("setBrand called...");
		this.brand = brand;
	}
	public void start() {
		System.out.println("DeskTop  started...");
	}
}
