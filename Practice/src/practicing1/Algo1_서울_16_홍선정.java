package practicing1;

import java.util.Scanner;

public class Algo1_서울_16_홍선정 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		int T = sc.nextInt();
		// 테스트케이스
		for (int tc = 1; tc <= T; tc++) {
			int N = sc.nextInt();

			// 알파벳 카운팅 담을 배열
			int[] count = new int[26];

			for (int j = 0; j < N; j++) {
				String s = sc.next();
				// 입력 받은 문자의 알파벳 횟수 카운트
				for (int i = 0; i < s.length(); i++) {
					char b = s.charAt(i);
					count[b - 'a']++;  // 인덱스값이 출력되야 함
//					if (count[b - 'a'] < 0) {
//						break;
//					}// 공백 입력 안됨
				}
			}

			int max = 0;
			for (int i = 0; i < 26; i++) {
				if (max < count[i]) {
					max = count[i];
				}
			}

			System.out.println("#" + tc + " " + max);
		}
	}
}
