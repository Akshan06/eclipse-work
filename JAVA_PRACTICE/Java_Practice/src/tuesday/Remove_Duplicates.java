package tuesday;
import java.util.*;



public class Remove_Duplicates {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="the day today is very very very cold day";
		String[] words= str.split(" ");
		Set<String> set=new LinkedHashSet<String>();
		
		for(String word:words) {
			set.add(word);
		}
		StringBuilder result = new StringBuilder();
		for(String word:set) {
			result.append(word).append(" ");
			
		}
		System.out.println(result.toString().trim());
		

	}
     
}
