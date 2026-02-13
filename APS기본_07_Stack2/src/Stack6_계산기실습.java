import java.util.HashMap;
import java.util.Map;
import java.util.Stack;

public class Stack6_계산기실습 {
	//계산기 문제는 한자리수라는 걸 가정 
	//알파벳으로 대체
	public static void main(String[] args) {
		String infix="(6+5*(2-8)/2)";
		
		//연산자 우선순위 (Map) 스택 내부
		Map<Character, Integer> priority=new HashMap<>();
		priority.put('*', 2);
		priority.put('/', 2);
		priority.put('%', 2);
		priority.put('+', 1);
		priority.put('-', 1);
		priority.put('(', 0);
		
		//for 피연산자
		StringBuilder postfix=new StringBuilder();
		
		// 연산자 담을 스택
		Stack<Character> op = new Stack<>();
		
		//글자 리딩
		for(int i=0; i<infix.length(); i++) {
			char tmp=infix.charAt(i);
			//1.  피연산자
			if(tmp>='0'&&tmp<='9') {
				postfix.append(tmp);
			}
			//2. 연산자 
			//2-1. 여는 소괄호 (우선순위 1)
			else if(tmp=='(') {
				op.push(tmp);
			}
			//2-2. 닫는 소괄호 (문자열로된 중위 표현에 괄호짝 문제 없다고 가정되야함)
			else if(tmp==')') {
				while(op.peek()!='(') {
					postfix.append(op.pop());
				}
				op.pop(); //여는 소괄호 버리기
			}
			//2-3. 연산자
			else {
				//공백상태라면
				if(op.isEmpty()) {
					op.push(tmp);
				}
				//
				else {
					//우선순위 비교해 처리
					while(!op.isEmpty()&&priority.get(op.peek())>=priority.get(tmp)) {
						postfix.append(op.pop());
					}
					op.push(tmp);
				}
			}
		}
		while(!op.isEmpty())
			postfix.append(op.pop());
		
		System.out.println(postfix);
	}
}
