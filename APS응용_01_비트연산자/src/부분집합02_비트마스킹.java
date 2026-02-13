import java.util.Arrays;

public class 부분집합02_비트마스킹 {
	public static void main(String[] args) {
		int N = 4;
//		int[] sel = new int[N];
		String[] 재료 = { "단무지", "삼겹살", "지단", "묵은지" };

//		for(int i=0; i<Math.pow(2, N); i++)
		for (int i = 0; i < (1 << N); i++) { // 소괄호 필수는 아닌데 for 가독성 쓰자. 두번째 자리는 끝 범위 지정이기 때문 ..!
			for (int j = 0; j < N; j++) {
				// 김밥 재료 있는지 확인
				if ((i & (1 << j)) != 0) {
					System.out.print(재료[j]);
				}
			}
			System.out.println();
		}
	}
}
