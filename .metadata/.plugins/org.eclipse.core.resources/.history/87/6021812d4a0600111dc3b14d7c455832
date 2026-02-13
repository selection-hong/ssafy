package 단순연결리스트;

class Node {
	// 데이터 필드 (이번에 문자열로 고정) -> 제너릭
	String data;

	// 링크 필드
	Node link; // 자신 노드 필드로 가질 수 있음!

	public Node() {
		// TODO Auto-generated constructor stub
	}

	public Node(String data) {
		this.data = data;
//		this.link=null;//Node null이 기본값이라 필요 없음 -> 직관적으로 보고 싶으면 넣어도 상관은 없음
	}

}

public class SinglyLinkedList {
	Node head; // 연결리스트의 시작점 (더미노드는 일단 사용x)

	int size;

	// 노드 삽입(첫번재 위치, 마지막 위치, 중간위치)
	// 첫번재 위치 삽입
	// 데이터를 받던지 or node 객체 만들어 파라미터 넘겨도 ㄱㅊ
	public void addFirst(String data) {
		// 1. Node 생성
		Node node = new Node(data);

		// Node 링크는 head 저장
		node.link = head;
		// head new node 가리킴
		head = node;
		size++;

	}

	// 마지막 위치 삽입
	public void addLast(String data) {
		if (size == 0) {
			addFirst(data);
			return;
		}

		// 노드 생성
		Node node = new Node(data);
		// 마지막 노드 탐색, 해당 위치에 넣음
		Node cur = head;

		while (cur.link != null) {
			cur = cur.link;
		}
		cur.link = node;
		size++;

	}

	// 중간 위치 삽입
	public void add(int idx, String data) {
		if (idx == 0) {
			addFirst(data);
		} else if (idx == size) {
			addLast(data);
		} else if (idx < 0 || idx > size) {
			// 커스텀이 가능하니
			// 음수라면 가장 앞에 넣기
			// 아주 큰 수라면 가장 뒤에 넣기
			// 예외 발생 시킬 수 있음
		} else {
			// 이전 노드를 찾겠다
			Node pre = get(idx - 1);

			Node node = new Node(data);

			node.link = pre.link;
			pre.link = node;

			size++;
		}
	}

	// idx 번째 값 조회
	public Node get(int idx) {
		if (idx < 0 || idx >= size) {
			return null;
		}
		Node cur = head;
		for (int i = 0; i < idx; i++) {
			cur = cur.link;
		}
		return cur;
	}

	// 삭제 첫 중간 마 나눠서
	public String removeFirst() {
		if (head == null)
			return null;

		// 데이터 확보
		String data = head.data;
		head = head.link;
		size--;

		return data;

	}

	public String remove(int idx) {
		if (idx == 0)
			return removeFirst();

		if (idx < 0 || idx >= size)
			return null;
		Node pre = get(idx - 1);// 이전 노드 가져오기
		Node rm = pre.link;// 이전 노드 이용해 가져오기

		// 지우고 싶은 데이터
		String data = rm.data;

		pre.link = rm.link;
//			pre.link=pre.link.link; 위와 같음

		size--;
		return data;
	}
	// 마지막 위치 삭제는 생략 -> 중간 위치 삭제 활용하면 됨.

	public void printList() {
		Node cur = head;
		if (head == null) {
			System.out.println("공백리스트");
			return;

		}
		while (cur != null) {
			System.out.println(cur.data + "->");
			cur = cur.link;
		}
		System.out.println();
	}

}
