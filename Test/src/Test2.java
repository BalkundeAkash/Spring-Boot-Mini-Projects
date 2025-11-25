
public class Test2 {
	public static void main(String[] args) {

		Child c = new Child();

	}
}

class Parent {
	public Parent(String a) {
		System.out.println("Parent");
	}

}

class Child extends Parent {

	public Child() {
		// TODO Auto-generated constructor stub
		super("a");
		System.out.println("child");
	}

}