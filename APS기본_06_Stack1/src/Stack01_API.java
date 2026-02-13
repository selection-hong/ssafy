import java.util.Stack;

public class Stack01_API {
	public static void main(String[] args) {
		//정수를 관리할 수 있는 스택
		Stack<Integer> stack=new Stack<>();
//		Stack<Perosn> stack=new Stack<>();
		
		//주요 메서드
		//1. push(item)
		stack.push(10);
		stack.push(20);
		stack.push(30);
		
		//2. pop() 마지막에 있는 걸 삭제할 것이기 때문에 파라미터 필요없음.
		int result=stack.pop();
		System.out.println(result);
		System.out.println(stack.pop());
		System.out.println(stack.pop());
		System.out.println(stack.pop());//없는데 빼려고 하면 예외발생
		
		//안전하게 pop 하려면공백 확인하고 꺼내자
		//3. isEmpty() or
		stack.empty(); 
		
		
		if(stack.isEmpty()) {
			
		}else {
			stack.pop();
		}
		if(!stack.isEmpty()) {
			stack.pop();
		}
		
		//4.size()
		stack.size(); //노드 몇개 인 지 확인 후 반환
		while(!stack.isEmpty()) {
			
		}
		while(stack.size()>0) {
			
		}
		//try-catch문으로 활용?
		
		//5. peek()
		stack.push(1000);
		System.out.println(stack.peek());
		
		
		stack.clear(); //스택 초기화
	}

}
