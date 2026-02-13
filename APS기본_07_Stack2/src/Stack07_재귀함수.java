public class Stack07_재귀함수 {
	static int cnt=0;
	public static void main(String[] args) {
//		function1();
		function2(10);
	}
	public static void function1() {
		System.out.println("함수 1 호출");
		System.out.println(cnt++);
		function1();
	}
	//재귀함수는 크게 2가지 부분
	public static void function2(int num) {
		//base case
		if(num==0) {}
		//recursive case
		else {
			System.out.println("카운트다운:" +num);
			function2(num-1);
		}
	}
}