import java.util.ArrayDeque;
import java.util.Queue;

public class 문제풀이01_요세푸스 {
	public static void main(String[] args) {
		int N=8;
		int K=3;
		//사람의 번호가 0번인지 1번인지 문제에서 확인
		//1번부터 N번
		Queue<Integer> q= new ArrayDeque<>();
		for(int i=1; i<N ;i++) {
			q.offer(i);
			
		}
		
		//q : 1~8 숫자가 들어있음
		//마지막까지 전부 출력 해보자
		int cnt=0;
		while(!q.isEmpty()) {
			int tmp=q.poll();
			cnt++;
			if(cnt==K) {
				System.out.println(tmp);
				cnt=0;
			}else {
				q.offer(tmp);
			}
		}
	}
}
