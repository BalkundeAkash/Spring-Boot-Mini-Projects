
public class Test {

	public static void main(String[] args) {

		Calculator c = new Calculator();

		int ad = c.add(100, 200);
		System.out.println(ad);
		
		int sb = c.sub(500, 200);
		System.out.println(sb);
	}

}

class Calculator 
{
	int add(int a, int b) {
		return a + b;
	}

	int sub(int a, int b) {
		return a - b;
	}
}
