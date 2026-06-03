package in.scalive.beans;

public class Student {
	
	private int roll;
	private String name;
	private Address addr;
	public Student() {
		System.out.println("Student bean created...");
	}
	public int getRoll() {
		return roll;
	}
	public void setRoll(int roll) {
		System.out.println("Initializing rollno...");
		this.roll = roll;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		System.out.println("Initializing name...");
		this.name = name;
	}
	public Address getAddr() {
		return addr;
	}
	public void setAddr(Address addr) {
		System.out.println("Address getting injected in Student");
		this.addr = addr;
	}
	
	

}
