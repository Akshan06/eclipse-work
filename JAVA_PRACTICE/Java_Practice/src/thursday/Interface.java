package thursday;
interface ITestA
{
	int num =10;
	void methodA();
}
interface ITestB
{
	int num = 20;
	void methodB();
}

class TestF implements ITestA,ITestB
{
	public void methodA() 
	{
		System.out.println("MethodA"+ITestA.num);
	}
	public void methodB()
	{
		System.out.println();
	}
}

public class Interface {

}
