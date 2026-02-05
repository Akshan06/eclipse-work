package day3;

public class Pattern {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
        int n = 5, num = 1;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) System.out.print(num++ + " ");
            System.out.println();
            
        }
	}
}
 

