
public class Test4 {
	public static void main(String[] args) {
		Parent3 p = new Parent3();
		p.m1(null);
	}
}

class Parent3 {
	void m1(String s) {
		System.out.println("String");
	}

	void m1(int i) {
		System.out.println("int");
	}
}
