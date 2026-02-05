package zeezeezee;

public class Pallindrome_Insert {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="abcdcba";
		String palindrome="";
		String toAdd="";
		int count=0;
		int start=0;
		int len=str.length()-1;
		int end=str.length()-1;
		while(start<end) {
			if(str.charAt(start)!=str.charAt(end)) {
				count++;
				palindrome=str+str.charAt(start);
				str=str+str.charAt(start);
			}    
			start++;
			end--;
		}
		System.out.println(count);
		System.out.println();
	}

}
