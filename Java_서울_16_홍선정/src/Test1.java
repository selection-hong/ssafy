
public class Test1 {

	public static void main(String[] args) {
		System.out.println("1부터 1000까지의 정수 중");
		int three=0;
		int seven=0;
		int sevennotthree=0;
		for(int i=1;i<1000;i++) {
			if(i%3==0) {
				three+=1;
			}
		}
		for(int i=1;i<1000;i++) {
			if(i%7==0) {
				seven+=1;
			}
		}
		for(int i=1;i<1000;i++) {
			if(i%7==0&&i%3!=0) {
				sevennotthree+=1;
			}
		}
		System.out.println("7의 배수는 " + seven+"개");
		System.out.println("3의 배수는 " + three+"개");
		System.out.println("7의 배수이면서 3의 배수는 아닌 정수를 더한 결과는 " + sevennotthree+"입니다.");

	}

}
