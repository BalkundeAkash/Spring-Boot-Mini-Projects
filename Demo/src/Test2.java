//What is Constructor?



public class Test2 {

	public static void main(String[] args) {
		
		Employee e1 = new Employee("john", "pune");
		
	}
}


class Employee
{
	private String name;
	private String address;
	private String email;
	private int age;
	
	public Employee(String name , String address) {
	
		this.name= name;
		this.address=address;
		
		System.out.println("name" + name + "address "+address);
		
	}
	
	
	
}