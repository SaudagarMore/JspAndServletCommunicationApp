package Com.Person;
public class Person {
	String name;
	String email;
	String contact;
	String dob;
	String fcolor;
	String pass;
	String sub;
	String gender;
	int age;
	
	public Person(String name, String email, String contact, String dob, String fcolor, String pass, String sub,
			String gender, int age) {
		super();
		this.name = name;
		this.email = email;
		this.contact = contact;
		this.dob = dob;
		this.fcolor = fcolor;
		this.pass = pass;
		this.sub = sub;
		this.gender = gender;
		this.age = age;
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
	public String getContact() {
		return contact;
	}
	public void setContact(String contact) {
		this.contact = contact;
	}
	public String getDob() {
		return dob;
	}
	public void setDob(String dob) {
		this.dob = dob;
	}
	public String getFcolor() {
		return fcolor;
	}
	public void setFcolor(String fcolor) {
		this.fcolor = fcolor;
	}
	public String getPass() {
		return pass;
	}
	public void setPass(String pass) {
		this.pass = pass;
	}
	public String getSub() {
		return sub;
	}
	public void setSub(String sub) {
		this.sub = sub;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
}
