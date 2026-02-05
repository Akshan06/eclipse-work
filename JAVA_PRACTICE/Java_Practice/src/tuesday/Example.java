package tuesday;
import java.util.*;

public class Example {
    public static void main(String[] args) {

        String str = "the day today is a very very very cold day";

        // Split into words (simple space-based split)
        String[] words = str.split(" ");

        // Count occurrences, preserving first-seen order
        Map<String, Integer> map = new LinkedHashMap<>();

        for (String w : words) {


            if(map.containsKey(w)) {
            	int value=map.get(w);
            	map.put(w, ++value);
            }
            else
            	map.put(w,1);
        }
        System.out.println(map);
        
        String str2="aaabbc";
        Map<Character,String>map2=new LinkedHasMap<Character,Integer>();
        for(int i = 0 ; i<str2.length();i++) { 
        	if(map2.containsKey(str2.charAt(i))) {
        		int vale = map2.get(str2.charAt(i));
        	}
        }
      }
 }


