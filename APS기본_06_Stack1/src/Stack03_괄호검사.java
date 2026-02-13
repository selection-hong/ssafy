
//예시코드는 소괄호만 쓸게요. 

import java.util.Stack;

public class Stack03_괄호검사 {
	//괄호검사
//	1. 여는 괄호와 닫는 괄호의 개수는 동일해야 한다
//	2. 여는 괄호는 닫는 괄호보다 먼저
//	3. 괄호는 포함관계여야만 함. (소괄호만 적용하|기로 해서 상관 없을 듯)
	
	public static void main(String[] args) {
		String str="(())()()";
		
		//스택 ->  여는 괄호 담음
		Stack<Character> stack=new Stack<>();
		boolean isOk=true;//괄호가 정상인지 아닌지 체크할 변수
		for(int i=0; i<str.length();i++) {
			if(str.charAt(i)=='(') {
				stack.push(str.charAt(i));
				//이번 문제 한정 소괄호 리터럴 넣을 수 있음.
			}//지금은 괄호로만 이루어진 문장, 문제에 따라 괄호로만 이루어져있는 문자열, 실제 문장일 수 있음
			else {
				if(stack.isEmpty()) {
					//공백 확인 블록이 수행된다는 뜻은 닫는 괄호 먼저 나옴. 
					isOk=false;
					break;
				}else {
					//여는 괄호 확인하고 나와 짝인지 확인 구현 ★
					char c=stack.pop();
				}
			}
		}
		//스택 공백을 검사 필요
		if(isOk&&stack.isEmpty()) {
			System.out.println("이상 무");
		}else {
			System.out.println("이슈 발생");
		}
		//
//		if(!isOk||!stack.isEmpty()){
//			System.out.println("이슈 발생");
//		}else {
//			System.out.println("이상 무");
//		} 
	}
}
