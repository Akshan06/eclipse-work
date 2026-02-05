package zeezeezee;

public class Camel_Case {
	public static void main(String[] args) {
		String str="number of students present";
		String camelCase="";
		int index=0;
		String[]words=str.split(" ");
		for(String word:words)
		{
			if(index!=0) {
				String first=(word.charAt(0)+"").toUpperCase();
				String rest=word.substring(1,word.length());
				word=first+rest;
			}
			camelCase=camelCase+word;
			index++;
		}
		System.out.println(camelCase);
	}

}
