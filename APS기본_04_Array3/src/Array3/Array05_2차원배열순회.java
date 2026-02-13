package Array3;

public class Array05_2차원배열순회 {
	public static void main(String[] args) {
		int[][] arr = { { 1, 2, 3, 4 }, { 5, 6, 7, 8 } };
		// 1. 행우선순회 방식
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr[i].length; j++) {
				System.out.println(arr[i][j]);
			} // 열을
			System.out.println();
		} // 행을
			// 2. 행우선순회 방식(역뱡향)
			// 2-1 for문 소괄호 건드리기
			// 2-2. 인덱스 건드리기

		// 3. 열우선순회 방식(정방향)
		 
	}
}