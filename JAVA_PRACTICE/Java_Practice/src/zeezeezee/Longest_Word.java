package zeezeezee;

public class Longest_Word {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="this is not what you thought";
		String[]words=str.split(" ");
		String longestWord=words[0];
		int len=words[0].length();
		for(String word:words)
		{
			if(word.length()>len) {
				len=word.length();
				longestWord=word;
			}
				
		}
		System.out.println(longestWord+ " is the longest word");

	}

}
