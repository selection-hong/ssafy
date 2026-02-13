package Array;

public class Array03_순차검색 {
	public static void main(String[] args) {
		int[] arr = { 56, 78, 67, 42, 25, 210 };
		int N = arr.length;
		// 순차검색
		System.out.println(searchWhileNoSort(arr, N, 788));
	}

	// arr: 찾고자하는 배열
	// N : 배열 길이
	// key : 찾는 값
	public static int searchWhileNoSort(int[] arr, int N, int key) { // for 문으로 구성해보기
		int i = 0;
		while (i < N) {
			if (arr[i] == key) {
				return i;
			}
			i++;
		}

		return -1;
	}

	public static int searchForSort(int[] arr, int N, int key) {
		for (int i = 0; i < N; i++) {
			if (arr[i] == key) {
				return i;
			}
		}
		return -1;

	}
}
