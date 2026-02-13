
public class String04_정수변환 {
	public static void main(String[] args) {
		 System.out.println(atoi("1234"));
	}
	//number 0, 양수로 가정
	// 음수나 실수인 경우는? 
	public static int atoi(String number) {
		int value=0;
		
		for(int i=0;i<number.length(); i++) {
			//기존의 있던 값 자릿수를 올림(10진법이기 때문에 *10)
			//value*=10
			value=(value*10)+number.charAt(i)-'0';//아스키코드 
		}
		return value;
	}
	
	//itoa 구현해보기
//	public static int itoa(int number) {
//		String value=" ";
//		int number=Integer.parseInt("-1234");
//		System.out.println(number);
//		
//		String strNumber=String.valueOf(number);
//		System.out.println(strNumber);
//		System.out.println(number+"");
//		
//		
//	}

}
