import java.util.Arrays;

public class Stack09_피보나치 {
	static int[] count=new int[100];
	public static void main(String[] args) {
		System.out.println(fibo(9));
		System.out.println(Arrays.toString(count));
	}
	//피보나치 수열 : 이전의 두개 값을 더해나가는 수열
	//초기값 2개는 결정이 필요
	public static int fibo(int n) {
//		if(n==0) return 0;
//		if(n==1) return 1;
		//음수 문제 보고 판단
		count[n]++;
		if(n<=1) return n;
		//재귀 호출
		return fibo(n-1)+fibo(n-2);
		
	}

}
