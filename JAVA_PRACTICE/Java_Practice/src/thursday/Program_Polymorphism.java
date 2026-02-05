package thursday;

class UserC
{
	int num1=10;
	void hello()
	{
		System.out.println("hello");
	}
}

class UserB extends UserC
{
	int num2=20;
	static void hello()
	{
		System.out.println("bye");
	}
}
public class Program_Polymorphism {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		UserC obj = new UserB();
		obj.hello();

	}

}
