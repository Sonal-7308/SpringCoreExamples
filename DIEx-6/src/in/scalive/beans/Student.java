package in.scalive.beans;

public class Student {
    private Vehicle v;
    public Student(Vehicle v) {
    	this.v=v;
    }
    public void goToCollege() {
    	v.transport();
    }
}
