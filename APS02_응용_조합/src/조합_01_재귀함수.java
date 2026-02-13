import java.util.Arrays;

public class 조합_01_재귀함수 {
	static String[] 재료;
	static String[] sel; //뽑은 조합 저장 임시배열 -> boolean(뽑았느지 여부만 체크)도 가능
	static int N, R; //N: 전체 재료 개수, R: 조합되는 재료 개수
	
	public static void main(String[] args) {
		//테메포문 -> 입력 받으면서 위의 값들을 초기화
		
		N=4;
		R=2;
		재료=new String[] {"상추", "패티", "토마토", "치즈"};
		sel=new String[R];
		
		comb(0,0);
	}
	//.재귀함수 (파라미터 최소로 한다면)
	
	//@idx 현재 고려 중인 재료
	//@sidx 뽑은 재료의 인덱스
	public static void comb(int idx, int sidx) {
		//종료파트(언제 종료가 되나..)
		//버거를 만들기 위한 재료를 다 뽑았다. -> 이제 풀이 로직 작성
		if(sidx==R) {
			System.out.println(Arrays.toString(sel));
			return;
		}
		
		//모든 재료를 전부 고려 -> 종료
		if(idx==N) {
			return;
		}
		//재귀파트
		// 재료 뽑은 경우
		sel[sidx]=재료[idx];
		comb(idx+1, sidx+1);
		// 뽑지 않은 경우
//		sel[sidx]=null; // 불필요 -> 어차피 덮어쓰임
		comb(idx+1, sidx);
	}

}
