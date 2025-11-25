
public class Test3 {
	public static void main(String[] args) {
		Child1 c = new Child1("john", "pune");

	}
}

abstract class Parent1 {
	private String name;
	private String address;

	public Parent1(String name, String address) {

		this.name = name;
		this.address = address;
	}

}

class Child1 extends Parent1 {

	public Child1(String name, String address) {
		super(name, address);
	}

}