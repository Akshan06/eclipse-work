package thursday;

public class Employee {
	int empId;
	String empName;
	public Employee(int empId, String empName)
	{
		this.empId=empId;
		this.empName=empName;	
	}
	void printData() {
		System.out.println(this.empId+" "+this.empName);
	}
	int getEmpId() {
		return this.empId;
	}
	void setEmpId(int empId) {
		this.empId=empId;
	}


}
