import java.util.Arrays;

public class Stack04_함수호출 {
	public static void main(String[] args) {
		System.out.println("메인함수 실행");
		int a = 10;
		function1();
		System.out.println(a);
		System.out.println("메인함수 종료");
	}
	
	public static void function1() {
		System.out.println("함수1 실행");
		int a = 100;
		int[] arr = {1,2,3};
		function2(a, arr);
		System.out.println(a);
		System.out.println(Arrays.toString(arr));
		System.out.println("함수1 종료");
	}
	public static void function2(int a, int[] arr) {
		System.out.println("함수2 실행");
		System.out.println(a);
		a = 1000;
		arr[1] = 1000;
		arr = new int[] {10,20,30};
		System.out.println(a);
		System.out.println("함수2 종료");
		System.out.println(Arrays.toString(arr));
	}
}
