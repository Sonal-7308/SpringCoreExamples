package in.scalive.beans;

public class Student {
	private int roll;
	private String name;
	private Address addr;

	public Student(int roll, String name, Address addr) {
		System.out.println("Initializing Student bean using constructor");
		this.roll = roll;
		this.name = name;
		this.addr = addr;
	}

	public int getRoll() {
		return roll;
	}

	public void setRoll(int roll) {
		this.roll = roll;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Address getAddr() {
		return addr;
	}

	public void setAddr(Address addr) {
		this.addr = addr;
	}
	

}
