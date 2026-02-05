package thursday;
@FunctionalInterface
interface Iuser
{
	int add(int num1 , int num2);
}

public class Functional_Interface {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		IUser user = (a,b)->
		{
			return a+b;
		};
		System.out.println(user.add(10,20));

	}

}
