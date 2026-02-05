package day2;

public class Tabl {
	public static void main(String[] args) {
		for(int num =2;num <= 20 ; num=num+2) {
			if(num%10==0)
				System.out.println("Bye");
			else if (num%4==0)
				System.out.println("Hello");
			else 
				System.out.println(num);
		}
	}

}
