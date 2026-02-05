package day2;

public class Implicit {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num=10;
		float marks =num;
		System.out.println(marks);
		
		num=(int)marks;
		System.out.println(num);
		
		long phone=987654321L;
		int num2=(int)phone;
		System.out.println(num2);

	}

}
