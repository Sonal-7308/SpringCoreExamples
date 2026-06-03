package in.scalive.beans;

public class CarRentalService {
	private Car car;

	public Car getCar() {
		return car;
	}

	public void setCar(Car car) {
		this.car = car;
		System.out.println("car injected in CarRentalService");
	}
    public void rentCar() {
    	System.out.println("Rented Car Info:");
    	System.out.println(car.getCarInfo());
    }
}
