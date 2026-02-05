package thursday;

class TestA {
	void hello() {
		System.out.println("Hellow");
	}

}
class TestB extends TestA {
	void hello() {
		System.out.println("Bye");
	}
}

public class Overriding {
	public static void main(String[] args) {
		TestB obj = new TestB();
		obj.hello();
	}
}