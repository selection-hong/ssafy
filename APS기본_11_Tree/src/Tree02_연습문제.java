import java.util.Scanner;

public class Tree02_연습문제 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		//2차원 배열로 트리 저장
		
//		시작번호가 0번인지, 1번인지 문제를 꼼꼼하게 읽고 판단
		int V = sc.nextInt(); //정점의 총 개수
		//이번 문제에서는 1번터 시작이었다!
		int[][] tree = new int[V+1][3]; //V번까지는 쓸꺼야
		//[0]:왼자, [1]:오자, [2]:부모
		
		//간선은 V-1개의 간선이 주어진다 (한줄로 주어진다)
		for(int i = 0 ; i<V-1; i++) {
			//부모 자식 순서로 입력이된다고함(이순서는 거의 고정)
			int p = sc.nextInt();
			int c = sc.nextInt();
			//해당문제에서는 부모번호가 작은것부터주고, 왼자부터준다.
			//왼자부터 채워야한다. (왼자가 있는지 쳌)
			if(tree[p][0] == 0) {
				tree[p][0] = c; //왼자 저장
			}else {
				tree[p][1] = c; //오자 저장
			}
			//부모의정보 저장
			tree[c][2] = p;
		}//간선입력
	}
	//전위 순회 코드를 작성해서 호출하기만 하면 끝(마숙)
}

