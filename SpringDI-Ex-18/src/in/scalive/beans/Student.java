package in.scalive.beans;

public class Student {
	private String name;

	public Student(String name) {
		this.name = name;
		System.out.println("Student obj created using string parameter const");
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
	

}
