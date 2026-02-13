import java.util.Scanner;

public class practicing {
}

// 데이터 : 문자열
// Node 객체 클래스 생성 -> 데이터 필드1, 링크필드1, 기본 생성자, data파라미터 생성자
class Node{
		String data;
		Node link;

		public Node() {
			// TODO Auto-generated constructor stub
		}
		
		public Node(String data) {
			this.data=data;
		}
		
}
	
public class SinglyLinkedList{
	
	Node head; //연결리스트의 시작점 (더미x)
	int size;
	
	
	public void addFirst(String data) {
		Node node=new Node(data);
		
		node.link=head;
		head=node;
		size++;
	}
	
	public void addLast(String data) {
		if(size==0) {
			addFirst(data);
			return;
		}
		Node node=new Node(data);
		
		Node cur=head;
		
		
	}
	/*
	 * List 클래스
	 *1. 삽입
	 * addFirst(String data) : void
	 * addLast(String data) : void
	 * add(int idx, String data) : void
	 * 2. 조회
	 * get(int idx) : Node
	 * 3. 삭제
	 * removeFirst() : String
	 * remove(int idx) : String
	 * 4. 출력
	 * printList(): void
	 */
	
}
