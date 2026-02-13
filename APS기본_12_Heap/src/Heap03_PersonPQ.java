import java.util.PriorityQueue;

class Person implements Comparable<Person>{
	String name;
	int age;
	
	 public Person() {
		// TODO Auto-generated constructor stub
	}

	public Person(String name, int age) {
		super();
		this.name = name;
		this.age = age;
	}

	@Override
	public String toString() {
		return "Person [name=" + name + ", age=" + age + "]";
	}

	@Override
	public int compareTo(Person o) {
		// int 음수(안바꿈), 0(동일), 양수(바꿈)
		//오름차순 
		return this.age-o.age;
		
	}
	
}


public class Heap03_PersonPQ {
	public static void main(String[] args) {
//		PriorityQueue<Integer> pq=new PriorityQueue<>();
//		PriorityQueue<String> pq=new PriorityQueue<>();
		PriorityQueue<Person> pq=new PriorityQueue<>();
		
		pq.add(new Person("양띵균", 45));
		pq.add(new Person("차지훈", 10));
		pq.add(new Person("손영주", 20));
		pq.add(new Person("우연우", 30));
		
		System.out.println(pq.poll());

	}
}
