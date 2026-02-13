
public class 조합_02_반복문 {
	public static void main(String[] args) {
		int N=5;
		int R=3;
		
		int[] arr= {0,1,2,3,4};
		
		//반복문을 이용한 코드는 R이 고정적일 때 사용
		for(int i=0; i<N-2; i++) {
			for(int j=i+1; j<N-1; j++) {
				for(int k=j+1; k<N; k++) {
					System.out.printf("%d %d %d\n", arr[i], arr[j], arr[k]);
				}//세번째
			}//두번째
		}//첫번째
	}

}
