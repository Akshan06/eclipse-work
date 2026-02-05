package selenium;

public class Pro7_Exception {

	public static void main(String[] args)  {
		// TODO Auto-generated method stub
		try {
			System.out.println("hello");
			//int num=10/0;
			
			int num=-1;
			if(num<0)
				throw new NegativeException("Num value is negative");
			//int num[]= {10,20};
			//System.out.println(num[100]);
			System.out.println("bye");
		}
		catch(ArithmeticException ex) {
			System.out.println("Arithemetic Exception Occurred");
		}
		catch(Exception ex) {
			System.out.println(ex.getMessage());
		}
	}

}


//this is an inteview quesiton of throws and finally for exception handling''when will finally not execute only henr system is not exit
