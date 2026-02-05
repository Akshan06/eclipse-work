package thursday;

public class Student {
	int rollNo;
	String name;
	Student(float data) {
		System.out.println("Float called");
	}
	Student(int rollNo,String name) 
	{
		this(12.9f);
		System.out.println("Parameterized");
		this.rollNo=rollNo;
		this.name=name;
	}
	Student() {
		this(10,"Rohan");
		System.out.println("Default constructor called");
	}

}
