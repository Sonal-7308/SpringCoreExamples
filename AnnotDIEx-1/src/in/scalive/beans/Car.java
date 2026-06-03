package in.scalive.beans;

public class Car {
	private String brand;
    public Car(String brand) {
    	System.out.println("Car bean created....");
    	this.brand=brand;
    }
    public String getBrand() {
		return brand;
	}
}
