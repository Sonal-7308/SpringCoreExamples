package in.scalive.driver;

import in.scalive.beans.Bike;
import in.scalive.beans.Bus;
import in.scalive.beans.Car;
import in.scalive.beans.Student;

public class UseStudent {
	public static void main(String[] args) {
		Bus bus=new Bus();
		Student s1=new Student(bus);
		s1.goToCollege();
		System.out.println();
		
		Bike bike=new Bike();
		Student s2=new Student(bike);
		s2.goToCollege();
		System.out.println();
		Car car=new Car();
		Student s3=new Student(car);
		s3.goToCollege();
		
	}

}
