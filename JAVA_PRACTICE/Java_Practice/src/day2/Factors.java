package day2;

public class Factors {
	public static void main(String[] args) {
		int n = 12;
		
		System.out.println("factors of : " + n + ": ");
		
		for(int i =1 ; i <=n ; i++) {
			if (n % i ==0) {
				System.out.println(i + " ");
			}
		}
	}

}
