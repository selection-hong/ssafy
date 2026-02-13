
public class Stack10_하노이탑 {

	public static void main(String[] args) {
		int n = 3; // 원반의 개수
		solveHanoi(n, 'A', 'C', 'B'); // A는 시작 기둥, C는 목표 기둥, B는 보조 기둥
	}

	// 하노이탑을 재귀적으로 해결하는 함수
	public static void solveHanoi(int n, char fromRod, char toRod, char auxRod) {
		if (n == 1) {
			System.out.println("원반 1을 " + fromRod + "에서 " + toRod + "로 이동");
			return;
		}

		// n-1개의 원반을 보조 기둥으로 이동
		solveHanoi(n - 1, fromRod, auxRod, toRod);

		// 가장 큰 원반을 목표 기둥으로 이동
		System.out.println("원반 " + n + "을 " + fromRod + "에서 " + toRod + "로 이동");

		// n-1개의 원반을 목표 기둥으로 이동
		solveHanoi(n - 1, auxRod, toRod, fromRod);
	}

}
