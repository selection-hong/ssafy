package Array;

import java.util.Arrays;


public class Sort04_RadixSort {
	public static void main(String[] args) {
		int[] arr = new int[] { 3, 7, 8, 7, 7, 7, 8, 5, 7, 4, 4 };
		// 카운팅 배열 -> 정렬된 배열을 내뱉는다. 새로운 배열이 필요해

		radixSort(arr);

		System.out.println(Arrays.toString(arr));
	}

	// 기수정렬(LSD방식)
	public static void radixSort(int[] arr) {
		// 최댓값 찾기(자릿수 계산)
		int max = arr[0];
		for (int v : arr) {
			if (v > max)
				max = v;
		} // 최댓값 뽑았다!
			// Python -> max(arr)

		// 1의 자리, 10의자리, 100의자리.... 정렬 시작
		for (int exp = 1; max / exp > 0; exp *= 10) {
			countingSort(arr, exp);
		}

	}

	public static void countingSort(int[] arr, int exp) {
		int n = arr.length;
		int[] output = new int[n]; // 정렬된 친구를 저장하는 배열
		int[] count = new int[10]; // 10진수를 쓰고 있으니 0~9가 나온다. 픽스

		// 1. 개수 세기
		for (int i = 0; i < n; i++) {
			int digit = (arr[i] / exp) % 10;
			count[digit]++;
		}
		// 2. 누적합
		for (int i = 1; i < 10; i++) {
			count[i] += count[i - 1];
		}
		// 3. 뒤에서부터 배치
		for (int i = n - 1; i >= 0; i--) {
			int digit = (arr[i] / exp) % 10;
			output[count[digit] - 1] = arr[i];
			count[digit]--;
		}
		// 4. output arr에 덮어버리기!
		for (int i = 0; i < n; i++) {
			arr[i] = output[i];
		}
	}

}
