
public class Test1 {

	public static void main(String[] args) {

		Parent p = new  Parent("John", 20);
		
	}
}

class Parent {
	private String name;
	private String email;
	private int age;
	
	
	public Parent(String name , int age) {
	 
		this.name = name;
		this.age = age;
		
		System.out.println("Name: " +name + "Age" + age);
		
	}
	
	

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

}