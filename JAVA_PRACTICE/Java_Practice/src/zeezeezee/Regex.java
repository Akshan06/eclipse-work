package zeezeezee;

public class Regex {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String email = "abc@coforge.com";
		String email1 = "abc12@coforge.com";
		String email2 = "abc123@coforge.com";
		String regex="^[A-Za-z]{3,6}[0-9]{0,2}_?@coforge.com$";
		System.out.println(email.matches(regex));
		System.out.println(email1.matches(regex));
		System.out.println(email2.matches(regex));

	}

}
