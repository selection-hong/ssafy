package Array3;

public class Array06_델타이동 {
	// 델타 정의(상하좌우) -> 전역 변수 선언 사용 대부분
	static int[] dr = { -1, 1, 0, 0 }; // 행의 변화량 dr | dx | di 등
	static int[] dc = { 0, 0, -1, 1 }; // 행의 변화량 dc | dy | dj 등
//	static int[][] drc= {{-1,0},{1,0},{0,-1},{0,1}};

	public static void main(String[] args) {
		int N = 3;
		int[][] arr = new int[][] { // [N][N]
				{ 1, 2, 3 }, { 4, 5, 6 }, { 7, 8, 9 } };
		int r = 1;
		int c = 1;
		// 4방향 탐색 진행, 배열의 길이 보다는 직접 리터럴 값을 쓰느게 보편적
		for (int d = 0; d < 4; d++) {
			int nr = r + dr[d]; // 다음 행의 좌표
			int nc = c + dc[d]; // 다음 열의 좌표
//			System.out.println("%d , %d", nr, nc); 높은 확률로 인덱스 에러

			// 다음 좌표로 가도 됨? 둘 중 하나
			// 1. 나는 범위 안에 있음
			if (nr >= 0 && nr < N && nc >= 0 && nc < N) {
				System.out.println(arr[nr][nc]);
			}
			// 2. 나는 범위 밖
			if (nr < 0 || nr >= N || nc < 0 || nc >= N) {
				continue;
			}
			System.out.println(arr[nr][nc]);
		}
	}
}
