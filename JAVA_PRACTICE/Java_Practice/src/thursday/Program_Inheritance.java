package thursday;

class Parent {
	
	String house;
	Parent(String house) { //we can add the parameterized value so child can give error so on line 12
		System.out.println("one");
		
	}

	Parent() { 
		System.out.println("two");
		
	}
}

class Child extends Parent {
	String car;
	
	Child()
	{
		super("3bhk");
		System.out.println("three");
	}
	
	Child(String house)
	{
		//this();
		//super(house);                                       //we use super keyword , we can call the properties for the parent class,it tells what the code is inherting
		System.out.println("four");
		
	}
}


public class Program_Inheritance {
	public static void main(String[] args) {
		Child child = new Child("3bhk");
	}

}
