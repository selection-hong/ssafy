import java.util.Arrays;
import java.util.Scanner;

public class String02_메서드 {
	public static void main(String[] args) {
		String str = "Hello";
		System.out.println(str.length());
		System.out.println("Hello".length());
		int len = new String("Hello").length(); // 익숙하지 않겠지만 가능하다.
		System.out.println(len);
		
		// 문자열은 특징: 불변성 -> 중간에 문자를 바꾸고 싶다.
		// 문자의 배열로 만들고 값을 갱신하고 다시 문자열로 바꾸자
//		System.out.println(str.charAt(1));
		char[] cArr1 = new char[str.length()];
		for (int i = 0; i < cArr1.length; i++) {
			cArr1[i] = str.charAt(i);
		} // 값을 수정하고, 다시 문자열로 만 들면 되겠다.

		System.out.println(cArr1);
		System.out.println(Arrays.toString(cArr1));

		char[] cArr2 = str.toCharArray();
		System.out.println(Arrays.toString(cArr2));

		// Java에서 문자1개 입력받는 방법 X
		Scanner sc = new Scanner(System.in);
//		char c = sc.next().charAt(0); //문자열을 입력받아서 0번인덱스를 가져와야함

		//내부에 내용이 있는 쳌 (패턴매칭)
		System.out.println(str.contains("la"));
		
		
		//split : 구분자를 이용하여 문자열 배열을 반환
		String[] numbers1 = "one,two,trhee".split(",");
		System.out.println(Arrays.toString(numbers1));
		String[] numbers2 = "one two trhee".split(" ");
		System.out.println(Arrays.toString(numbers2));
		
		//substring (시작, 끝(경계))
		System.out.println(str.substring(0, 3));
	}
}
