class MyStack { // static 으로 객체 생성해도 됨.
	// 클래스를 제너릭으로 설계하는 것도 좋아!
	// 문자열의 크기는 어떻게 설정하는 것이 좋을까? 문제 입력 조건의 대략적 범위 or 최대범위 (10만~100만)
	String[] stack = new String[10];
	int top = -1; // 배열 이용 구현 -1 공백!

	// push
	boolean push(String item) {
		// 배열을 이용한 구현 -> 막 넣으면 안됨. size를 벗어나는 지 확인 필요
		// 배열 자리가 있는 지 확인
		if(isFull3()) {
			//가득 차 있다면
			System.out.println("가득 차 있다. 못 넣음");
			//배열 자리 2배로 만들어서 넣어보자! try해보기
			return false;
		}
		//넣을 수 있는 상태 top 증가시키고 아이템 넣겠다.
//		top+=1;
//		stack[top]=item;
		stack[++top]=item;
		return true;
	}
	String pop() {
		//막 빼면 되나? 공백 확인 필요
		if(empty()) {
			System.out.println("뺄 거 없다.");
			return null;
		}
		String result = stack[top];
//		top-=1;
//		return result;
		return stack[top--];
	}
	
	String peek() {
		if(empty()) {
		System.out.println("공백이야");
		return null;
		}
		return stack[top];
	}
	
	boolean empty() {
		return top==-1;
	}

	boolean isFull() {
		if (top == stack.length - 1) {
			return true;
		} else {
			return false;
		}
	}
	boolean isFull2() {
		if(top==stack.length-1)
			return true;
		else
			return false;
	}
	
	boolean isFull3() {
		return top==stack.length-1; //항상 활용 가능한 것은 아님
	}

}

public class Stack02_Array구현 {

	public static void main(String[] args) {
		MyStack s=new MyStack();
		
		s.push("Yang");
		

	}
}
