package day2;

public class Nested {
	public static void main(String[] args) {
		int age=18;
		char gender='F';
		if(age==18) {
			if(gender=='F') 
				System.out.println("Congrats on your first vote girl");
			else 
				System.out.println("Congrats on your first vote boy");
		}
		else if(age>18) {
			System.out.println("you can vote");
		}
		else {
			System.out.println("you cannot vote");
		}
	}

}
