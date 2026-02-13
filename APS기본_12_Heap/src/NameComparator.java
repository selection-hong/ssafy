import java.util.Comparator;

public class NameComparator implements Comparator<Person>{
	
	//문자열 비교(이름 오름차순)
	@Override
	public int compare(Person o1, Person o2) {
		// TODO Auto-generated method stub
		return o1.name.compareTo(o2.name);
		
		
	}
}
