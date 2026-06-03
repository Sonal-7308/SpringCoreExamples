package in.scalive.beans;

public class Emp {
	private String name;
	private String designation;
	private float salary;

	public Emp(String name, String designation) {
		this.name = name;
		this.designation = designation;
		System.out.println("Emp obj created using str-str constructor");
	}
	
	public Emp(float salary,String name) {
		this.name = name;
		this.salary = salary;
		System.out.println("Emp obj created using float-str constructor");
	}
	public Emp(String designation, float salary) {
		this.designation = designation;
		this.salary = salary;
		System.out.println("Emp obj created using str-float constructor");
	}
	public void display() {
		System.out.println("name:"+this.name);
		System.out.println("designation:"+this.designation);
		System.out.println("salary:"+this.salary);
	}

}
