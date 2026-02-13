
public class Queue03_원형큐 {
	//배열처럼 보이지만 원형으로 연결되어 있다고 생각
	//한칸을 비워둠으로써 공백 /포화 구분
	//아래의 5개의 크기를 가지고 있으면 최대 저장갯수 4개
	public static String[] cQ=new String[5];
	public static int front=0, rear=0;
	public static void main(String[] args) {
		
	}
	
	//공백 확인
	public static boolean isEmpty() {
		return front==rear;
	}// 선형큐와 동일
	
	//포화 확인 -> rear 가 가르키는 다음칸이 front가 가리키는 칸과 동일하면 포화
	public static boolean isFull() {
		return front==(rear+1)%cQ.length;
	}
	
	//삽입
	public static void enQueue(String item) {
		if(isFull()) {
			//블라
			return;
		}
		//rear를 증가만 시킴 -> 선형큐에서
		//rear를 증가시키고 나머지 연산 진행 -> 원형큐에서
		rear = (rear+1)%cQ.length;
		cQ[rear]=item;
		
	}
	
	//삭제
	public static String deQueue(String item) {
		//공백 확인
		if(isEmpty()) {
			System.out.println("공백");
			//로그 찍던지, 예외 던지던지, 배열의 크기를 키우던지~
			return null;
		}
		front=(front+1)%cQ.length;
		return cQ[front];
		
	}			
			
}
