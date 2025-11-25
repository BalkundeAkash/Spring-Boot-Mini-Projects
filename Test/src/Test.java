
public class Test {
	public static void main(String[] args) {
		Students s1 = new Students("john", "12123");
		Students s2 = new Students("bob", "12182", "b@gmail.com");
	}
}

class Students {
	private String name;
	private String address;
	private String email;
	private String adhar;

	// constructor

	public Students(String name, String address) {

		this.name = name;
		this.address = address;
		System.out.println(name);
		System.out.println(address);
	}

	public Students(String name, String email, String adhar) {

		this.name = name;
		this.email = email;
		this.adhar = adhar;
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