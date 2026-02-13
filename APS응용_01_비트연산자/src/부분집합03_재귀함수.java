import java.util.Arrays;

public class 부분집합03_재귀함수 {
	static int N=3;
	static boolean[] sel= new boolean[N];
	static String[] 재료 = {"삼겹살", "지단", "묵은지" };
	
	public static void main(String[] args) {
		//static 변수는 tc for문안에서 입력받고 초기화
		powerset(0);
	}
	//idx번째 재료를 넣을 건지 판단
	static void powerset(int idx) {
		//종료파트
		if(idx==N) {
			//작업을 해
			for(int i=0; i<N; i++) {
				if(sel[i]) {
					System.out.println(재료[i]);
				}
			}
			System.out.println();
			return;
		}
		//재귀파트
		sel[idx]=true;
		powerset(idx+1);
		
		sel[idx]=false;
		powerset(idx+1);
	}
}
