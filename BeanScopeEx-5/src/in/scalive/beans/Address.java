package in.scalive.beans;

public class Address {
	private int houseNo;
	private String city;

	public Address() {
		System.out.println("Adress bean created...");
	}

	public int getHouseNo() {
		return houseNo;
	}

	public void setHouseNo(int houseNo) {
		System.out.println("Initializing houseNo...");
		this.houseNo = houseNo;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		System.out.println("Initializing city...");
		this.city = city;
	}

}
