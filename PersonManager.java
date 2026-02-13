package ssafit_211215;

import java.util.List;

public class PersonManager {
	
	private List<Person> personList=new ArrayList<>();
	
	public PersonManager() {
		// TODO Auto-generated constructor stub
	}
	
	
	public boolean personAdd(Person person) {
		if(personList.size()>=5) {
			System.out.println("아이디 저장은 최대 5개까지 가능합니다.");
			return false;
		}
		if (person==null)
			return false;
		personList.add(person);
		
		return true;
	}
	
	public List<Person> 
	
}
