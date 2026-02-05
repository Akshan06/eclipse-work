package zeezeezee;

public class Count {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str = "hello this is rainy";
		int sp = 0;
		System.out.println(str.split(" ").length); // to count the length with splitting with spaces
		for(int i=0;i<str.length();i++) {
			if(str.charAt(i)==' ')
				sp++;
		}
		System.out.println(sp+1);

	}

}
