package Com.Person;

import java.util.ArrayList;
import java.util.List;

public class PersonDao {
	static List<Person> PersonDeatils = new ArrayList<>();

	public void AddPerson(Person p1) {
		PersonDeatils.add(p1);
	}

	public List<Person> GetAllPresonDetails() {
		return PersonDeatils;
	}
}