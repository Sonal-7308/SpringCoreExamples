package in.scalive.beans;

public class Car {
	private String carName;
    public Car(String name) {
    	this.carName=name;
    	System.out.println("Car bean created....");
    }
    public String getCarName(){
		return carName;
	}
}
