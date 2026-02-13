import java.util.ArrayList;
import java.util.List;

public class 조합_04_중복조합 {
	static String[] 재료;
	static int N, R; //N: 전체 재료 개수, R: 조합되는 재료 개수
	static List<List<String>> result; //결과를 모을 리스트
	
	public static void main(String[] args) {
		//테메포문 -> 입력 받으면서 위의 값들을 초기화
		N=4;
		R=2;
		재료=new String[] {"상추", "패티", "토마토", "치즈"};
		result=new ArrayList<>();
		
		comb(0,new ArrayList<String>());
		
		
//		for(String [] str: result) {
//			System.out.println(Arrays.toString(str));
//		}
		for(List<String> tmp: result) {
			System.out.println(tmp);
		}
	}
	public static void comb(int idx, ArrayList<String> sel) {
		//종료파트(언제 종료가 되나..)
		//버거를 만들기 위한 재료를 다 뽑았다. -> 이제 풀이 로직 작성
		if(sel.size()==R) {
//			System.out.println(sel);
//			result.add(sel); //  깊은 복사 필요
			//깊은 복사
//			List<String> tmp=new ArrayList<>();
//			for(String str: sel) {
//				tmp.add(str);
//			}
//			result.add(tmp);
			result.add(new ArrayList<>(sel)); 
			
			
			return;
		}
		
		//재귀파트
		for(int i=idx ; i<	N; i++) { //N까지 접근하면 안됨
			sel.add(재료[i]);
			comb(i, sel);
			sel.remove(sel.size()-1);
		}
	}

}
