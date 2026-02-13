import java.util.Scanner;
import java.util.Stack;

public class Stack05_뒤로앞으로 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		String page="Google";
		Stack<String> 뒤로 = new Stack<>();
		Stack<String> 앞으로 = new Stack<>();
		
		while(true) {
			System.out.println("1. 새로운 페이지 방문");
			System.out.println("2. 뒤로가기");
			System.out.println("3. 앞으로");
			System.out.println("0. 종료하기(그외 아무거나 눌러도)");
			
			int cmd=sc.nextInt();
			
			switch (cmd) { // 상하좌우 검색 시 break 활용 안하는 경우로 구현 가능
			case 1:
				System.out.println("새로운 페이지 입력");
				//1. 현재 페이지 뒤로 스택에 push
				뒤로.push(page);
				//2. 새로운 페이지 입력
				page=sc.next(); //공백 없다고 가정
				//3. 앞으로 스택 비우기 - 반복문으로 꺼내기/ 새로운 스택 생성으로 덮어버리기/ clear() 사용하기
				앞으로.clear();
				//4. 현재 페이지 출력
				System.out.println("현재페이지" + page);
				break;
			case 2:
				//뒤로가기
				if(뒤로.isEmpty()) {
					System.out.println("뒤로 못감");
				}else {
					System.out.println("뒤로 이동");
					//1. 현재 페이지를 앞으로 스택에 push
					앞으로.push(page);
					//2. 현재 페이지는 뒤로 스택에서 꺼내옴
					page=뒤로.pop();
					System.out.println("현재페이지"+page);
				}
				break;
			case 3:
				//앞으로 가기
				if(앞으로.isEmpty()) {
					System.out.println("앞으로 갈 게 없음");
					
					
				}else {
					//1. 현재페이지 뒤로 스택에 놓고
					뒤로.push(page);
					page=앞으로.pop();
					System.out.println("현재페이지"+page);
				}
				break;

			default:
				System.out.println("종료합니다.");
				return;
			}
		}
	}
}
