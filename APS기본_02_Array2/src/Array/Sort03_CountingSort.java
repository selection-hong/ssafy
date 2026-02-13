package Array;

public class Sort03_CountingSort {
	public static void main(String[] args) {
		int[] arr = new int[] { 3, 7, 8, 7, 7, 7, 8, 5, 7, 4, 4 };
		// 카운팅 배열 -> 정렬된 배열 내뱉음, 새로운 배열이 필요해

		int[] sortedArr = countingSort(arr); // 새로운 배열에 저장하는 게 좋겠져
//		arr=countingSort(arr); 원본 배열 덮어버리는 거라 고민이 필요함
	}

	public static int[] countingSort(int[] arr) {
		int N = arr.length;
		// 1. 가장 큰 값 찾기(음수인 경우는 고민 필요) 일단, 0과 양수로만 가정
		int K = -1;
		for (int i = 0; i < N; i++) {
			if (arr[i] > K)
				K = arr[i];
		}
		// 2. couting
		int[] count = new int[K + 1]; // K까지 인덱스 활용
		for(int i=0; i<N; i++) {
			int idx=arr[i]; // i번째 값을 인덱스로 하는 배열 이용해 counting
			count[idx]+=1;
			//아래와 같이 줄여쓰기 가능 -> 익숙해지면 활용해보세요
//			count[arr[i]]++;
		}
		//3. 누적합 구하기(경계값 파악)
		//for(int i=1; i<count.length;i++)
		for(int i=1; i<K+1;i++) {
			count[i]+=count[i-1];
		}
		//4. 역방향으로 원본 순회
		int[] sortedArr=new int[N];
		for(int i=N-1; i>=0; i--) {// 원본 배열과 동일 크기 배열 필요
			int num=arr[i];
			int idx=count[num]-1;
			sortedArr[idx]=num;
			count[num]--; //
		}
		return sortedArr;
	}

}
