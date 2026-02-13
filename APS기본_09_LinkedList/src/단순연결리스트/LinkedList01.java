package 단순연결리스트;

public class LinkedList01 {
	public static void main(String[] args) {
		SinglyLinkedList list = new SinglyLinkedList();
		// 내부적으로 기본값 head null값과, size 0값으로 초기화 시켜둠. -> 생성자 선언 안해도
		list.printList();
		list.addFirst("박민규");
		list.addLast("지유림");
		list.add(1, "황영우");
		
		list.printList();

	}


}
