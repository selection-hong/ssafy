package 단순연결리스트;

public class Sort05_삽입정렬 {
	public static void main(String[] args) {
		int [] arr= {56, 78, 67, 42, 25, 210};
		
		//0번은 S - 정렬집합에 있음 -> 인덱스 1부터 시작
		for(int i=1;i<arr.length;i++) {
			int key=arr[i];
			int j;
			for(j=i-1; j>=0&&key<arr[j]; j--) {
				arr[j+1]= arr[j];
			}//뒤로 밀착 과정
			
			arr[j+1]=key;
		}
	}

}
