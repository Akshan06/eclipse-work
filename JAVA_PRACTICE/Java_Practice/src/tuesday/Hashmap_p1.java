package tuesday;
import java.util.*;
import java.util.Map.*;
public class Hashmap_p1 {
	public static void main(String[] args) {
		Map<Integer, String> map=new HashMap<Integer,String>();
		map.put(1, "A");
		map.put(2, "B");
		map.put(3, "C");
		
		for(Entry<Integer,String>e:map.entrySet())
		{
			System.out.println(e.getKey()+":"+e.getValue());
		}
		String value=map.get(3);
		System.out.println(value);
		map.remove(3);
		System.out.println(map);
		System.out.println(map.containsKey(4));
		
	}
	
 
}
 

 