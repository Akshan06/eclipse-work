package zeezeezee;

public class Prefix {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String words[]= {"manly","men","nantos","mantte"};
		String prefix="";
		String check="";
		boolean notPrefix=false;
		for(int i =0;i<words[0].length();i++) {
			check=check+words[0].charAt(i);
			for(String word:words) {
				if(word.startsWith(check))
				{
					
				}
				else
				{
					notPrefix=true;
					break;
				}
			}
			System.out.println(prefix);
		}

	}

}
