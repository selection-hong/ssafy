import java.util.Arrays;

public class Sort01_BubbleSort {
	public static void main(String[] args) {
		int [] arr= {56, 78, 67, 42, 25, 210};
		
		int N=arr.length;
		
		for(int i=0; i<N-1; i++) {
			int minIdx=i;//현재 정렬하고 싶은 자리가 가장 작은 값이라고 가정
			for(int j=i+1;j<N;j++) {
				//오름차순 정렬
				if(arr[minIdx]>arr[j]) {
					minIdx=j;
				}                                             
				//가장 작은 값 인덱스 찾음
				int tmp=arr[i];
				arr[i]=arr[minIdx];
				arr[minIdx]=tmp;
			}
			System.out.println(Arrays.toString(arr));
		}// 사이클 의미
	}

}
