package zeezeezee;

public class Minimum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="today is a rainy day";
		StringBuilder reverseWord = new StringBuilder();
		String[]words=str.split(" ");
		for(String word:words)
		{
			StringBuilder sb = new StringBuilder(word);
			reverseWord.append(sb.reverse().append(" "));
		}
		System.out.println(reverseWord.toString().trim());

	}

}
 