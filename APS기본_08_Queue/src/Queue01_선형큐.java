

public class Queue01_선형큐 {
	
	public static int[] queue=new int[10];//size 문제를 보고 결정
	public static int front=-1; //데이터 삭제 위치
	public static int rear=-1;  //데이터 삽입 위치
	public static void main(String[] args) {
		
		//테케마다 포문 안에서 초기화
		enQueue(10);
		enQueue(20);
		enQueue(30);
		enQueue(40);
		while(!isEmpty()) {
			System.out.println(deQueue());
		}
		
	}
	
	//공백체크
	public static boolean isEmpty() {
//		if(front == rear) return true;
//		return false;
		return front==rear;
	}
	//포화체크 : rear가 마지막 인덱스 위치라면
	//배열이니까 확인
	public static boolean isFull() {
		return rear==queue.length-1;
	}
	//삽입
	public static void enQueue(int item) {
		//포화체크 -> 따로 메서드화 시킨다면 가독성, 확장성 굳
		if(isFull()) {
			System.out.println("가득차서 못 넣어요");
//			return; 쓰던지
		}else { //else 만들던지
//			rear+=1;
//			queue[rear]=item;
			queue[++rear]=item;
		}
		
	}
	public static Integer deQueue() {
		//공백검사
		if(isEmpty()) {
			System.out.println("꺼낼 값이 없어요.");
//			return -1;//데이터가 음수를 포함할 경우 위험
//			return Integer.MAX_VALUE; // 반환타입을 int로 설정할 경우 활용 - -22억 어쩌고 값ㅁ
			return null;
		}
		return queue[++front]; //실제 데이터 지운 거 아님.
		
	}
	//초기화용인데 잘 안씀 -> 보통 테케포문 안에서 초기화
	public static void createQueue(int size) {
		queue=new int[size];
		front = rear =-1;
	}
}