class Node{
	Integer data;
	Node link;
	
	public Node(int data) {
		this.data=data;
		
	}
}

public class LinkedList03_연결스택 {
	Node top; // 가장 앞에 넣고 뺄 포인터 변수가 필요 
	
	public boolean isEmpty() {
		return top==null;
	}
	
	//조회(확인)
	public Integer peek() {
		if(isEmpty()) return null;
		return top.data;
	}
	
	//삽입
	public void push(int data) {
		Node node=new Node(data);//노드생성
		node.link=top;//top이 null인지 상관없음.
		top=node; //top을 옮겨
	}
	public Integer pop() {
		if(isEmpty()) return null;
		int data=top.data;
		top=top.link;			//개수 1개라서 문제가 될까?
		return data;
	}
	
	
	
}

