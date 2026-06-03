package in.scalive.beans;

public class Student {
    private int roll;
    private String name;
    private Teacher teacher;
	public Student() {
		System.out.println("Student bean created...");
	}
	public void setRoll(int roll) {
		this.roll = roll;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setTeacher(Teacher teacher) {
		System.out.println("Teacher bean injected in Student..");
		this.teacher = teacher;
	}

	public void display() {
		System.out.println("Student name:"+name);
		System.out.println("Student roll:"+roll);
		System.out.println("Student's teacher:"+teacher.getName());
	}
    
}
