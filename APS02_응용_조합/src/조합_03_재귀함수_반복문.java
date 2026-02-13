import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class 조합_03_재귀함수_반복문 {
	static String[] 재료;
	static String[] sel; //뽑은 조합 저장 임시배열 -> boolean(뽑았느지 여부만 체크)도 가능
	static int N, R; //N: 전체 재료 개수, R: 조합되는 재료 개수
	static List<String[]> result; //결과를 모을 리스트
	
	public static void main(String[] args) {
		//테메포문 -> 입력 받으면서 위의 값들을 초기화
		
		N=4;
		R=2;
		재료=new String[] {"상추", "패티", "토마토", "치즈"};
		sel=new String[R];
		result=new ArrayList<>();
		
		comb(0,0);
		
		for(String [] str: result) {
			System.out.println(Arrays.toString(str));
		}
	}
	//.재귀함수 (파라미터 최소로 한다면)
	
	//@idx 시작위치
	//@sidx 뽑은 재료의 인덱스
	public static void comb(int idx, int sidx) {
		//종료파트(언제 종료가 되나..)
		//버거를 만들기 위한 재료를 다 뽑았다. -> 이제 풀이 로직 작성
		if(sidx==R) {
//			System.out.println(Arrays.toString(sel));
//			result.add(sel); //  깊은 복사 필요
			//깊은 복사 코드 구현해보기
			
			return;
		}
		
		
		//재귀파트
		for(int i=idx ; i<=N-R+sidx; i++) { //5
			sel[sidx]=재료[i];
			comb(i+1, sidx+1);
		}
	}

}
