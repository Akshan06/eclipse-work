package tuesday;
import java.util.*;

class Person {
	String name;
	int age;
	public Person (String name , int age) {
		this.name=name;
		this.age=age;
	}
	@Override
	public int hashCode() {
		return Objects.hash(age,name);
	}
	@Override
	public boolean equals(Object obj) {
		if(this == obj)
			return true;
		if(obj==null)
			return false;
		if(getClass() != obj.getClass())
			return false;
		Person other = (Person) obj;
		return age == other .age && Objects.equals(name,other.name);
	}
}
public class Program_Hashcode {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Person p1 = new Person("Rahul",20);
		Person p2 = new Person("Rahul",20);
		Set<Person>setA= new HashSet<Person>();
		setA.add(p1);
		setA.add(p2);
		for(Person p:setA) {
			System.out.println(p.name+" ");
		}

	}

}
