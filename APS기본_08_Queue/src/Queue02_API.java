import java.util.ArrayDeque;
import java.util.LinkedList;
import java.util.Queue;

public class Queue02_API {
	public static void main(String[] args) {
		// queue 직접 구현하기 보다는 컬렉션 프레임워크에 있는 큐 사용
		// Queue 는 인터페이스 -> 구현체가 필요해!
		//1. LinkedList
		//2. ArrayDeque
		Queue<String> queue = new LinkedList<>();
		Queue<String> queue2 = new ArrayDeque<>(); //요즘 더 많이 쓰이는 추세
		
		//추가
		queue.add("김기태");
		queue.offer("황덕");// 비어있으면 null값 반환
		
		//삭제
		System.out.println(queue.remove());
		System.out.println(queue.poll()); // 비어있으면 null값 반환
		
		//조회
		System.out.println(queue.element());
		System.out.println(queue.peek());// 비어있으면 null값 반환
		//나머지 예외 발생
	}

}
