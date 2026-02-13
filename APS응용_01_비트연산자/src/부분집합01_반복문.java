import java.util.Arrays;

public class 부분집합01_반복문 {
	public static void main(String[] args) {
		int N = 4;
		int[] sel = new int[N];
		String[] 재료 = { "단무지", "삼겹살", "지단", "묵은지" };

		// 반복문의 개수 N개 만큼
		for (int i = 0; i < 2; i++) { // 끄고 켜고
			sel[0] = i;
			for (int j = 0; j < 2; j++) {
				sel[1] = j;
				for (int k = 0; k < 2; k++) {
					sel[2] = k;
					for (int l = 0; l < 2; l++) {
						sel[3] = l;
						////////////
						// 무슨 김밥?
						System.out.println(Arrays.toString(sel));
						for (int a = 0; a < N; a++) {
							if (sel[a] == 1)
								System.out.print(재료[a]);
						}
						System.out.println("김밥");
					}
				}
			}
		}
	}
}
