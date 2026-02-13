package Array;

public class Array04_이진탐색 {
	//선언은 전역으로 선언하고
	static int[] arr;
	
	public static void main(String[] args) {
		//초기화는 메인함수(데케포문 안에서)
		arr=new int[] {3,6,9,11,22,33};
		//Arrays.sort(arr); 정렬이 되어 있지 않다면
	}
	public static int binarySearch(int key) {
		//범위 컨트롤 변수 2개
		int L=0;
		int R= arr.length-1; //마지막 인덱스
		
		while(L<=R) {
			int mid=(L+R)/2; //소수점 버려짐 if 연산 시 int 범위 (2억)넘어버리면 음수값 출력
			if(arr[mid]==key) return mid;
			else if(arr[mid]>key)
				R=mid-1;
			else 
				L=mid+1;
		}
		return -1;
	}

}
