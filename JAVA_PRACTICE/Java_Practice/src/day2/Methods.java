package day2;

public class Methods {
static void sum(int a, int b)
{
	System.out.println(a+b);
}
static int sub(int a, int b)
{
	return b-a;
}
	public static void main(String[] args) {
		sum(10,20);
		int result=sub(10,20);
		System.out.println(result);
	}
}
