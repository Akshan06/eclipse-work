package zeezeezee;

public class Pro_StringBuilder {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		StringBuilder sb=new StringBuilder("hello");
		System.out.println(sb.reverse());
		
		String str = "hello";
		StringBuilder reverse = new StringBuilder();
		for(int i = str.length()-1 ; i <= 0; i-- ) {
			reverse=reverse.append(str.charAt(i));
			
		}
		System.out.println(reverse);
	}

}
