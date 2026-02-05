package thursday;

public class Employee2 {
	static {
		System.out.println("Static block");
	}
	Employee2() {
		System.out.println();
	}
	int empId;
	String empName;
	final static String companyName="Coforge";


}
