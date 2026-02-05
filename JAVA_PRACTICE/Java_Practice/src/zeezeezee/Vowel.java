package zeezeezee;

public class Vowel {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="java is a very good language";
		String result = str.replaceAll("[AEIOUaeiou]", "");
		System.out.println("Original : "+ str);
		System.out.println("Without Vowels : "+ result);
		

	}

}
