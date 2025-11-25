
public class Constructor {
	public static void main(String[] args) {

		Student s1 = new Student();

	}
}

class Student {
	private String name;
	private String address;
	private String email;
	private String adhar;

	public Student() {

		System.out.println("Hi");
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getAdhar() {
		return adhar;
	}

	public void setAdhar(String adhar) {
		this.adhar = adhar;
	}

}