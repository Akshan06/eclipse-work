package thursday;

final class User1 {
	final int num=10;
	final void hello() 
	{
		System.out.println("helo");
	}
}

class UserA extends User1 
{
	void hello()
	{
		System.out.println("bye");
	}
}
public class Final {
	public static void main(String[] args) {
		User1 user = new User1();
	}

}
