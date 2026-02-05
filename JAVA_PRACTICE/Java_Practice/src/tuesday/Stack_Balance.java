package tuesday;
import java.util.*;
public class Stack_Balance {

	public static void main(String[] args) {
		String str="[[[]]]";
		boolean flag=false;
		Stack<Character>stack=new Stack<Character>();
		for(int i =0;i<=str.length()-1;i++) {
			if(str.charAt(i)=='[')
				stack.push('[');
			else {
				if(stack.isEmpty()) {
					flag=true;
					System.out.println("not balanced");
					break;
					
				}
				stack.pop();
			}
		}
		
		if(stack.isEmpty() && !flag) 
			System.out.println("Balanced");
		else if(!flag) {
			System.out.println("not balanced");		
		}
	}

}
