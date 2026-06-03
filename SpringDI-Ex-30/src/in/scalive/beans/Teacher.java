package in.scalive.beans;

public class Teacher {
    private String name;
    private Student student;
	public Teacher() {
		System.out.println("Teacher bean created...");
	}
	public Student getStudent() {
		return student;
	}
	public void setStudent(Student student) {
		System.out.println("Student bean injected in Teacher");
		this.student = student;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	
    
}
