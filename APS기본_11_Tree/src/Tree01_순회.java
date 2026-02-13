
public class Tree01_순회 {
	//1차원 배열을 이용한 입력
	static char[] tree= {'\u0000', 'A', 'B','C','D','E','G','\u0000','\u0000','F','H','I'};
	static int N=tree.length;
	
	public static void main(String[] args) {
		System.out.print("전위 탐색 ");
		preOrder(1);
		System.out.println();
		System.out.print("중위 탐색 ");
		inOrder(1);
		System.out.println();
		System.out.print("후위 탐색 ");
		postOrder(1);
	}
	//전위순회(VLR)
	public static void preOrder(int v) {
		if(v>=N || tree[v]=='\u0000') return;
		System.out.print(tree[v]);
		//왼자탐색
		preOrder(v*2);
		//오자탐색
		preOrder(v*2+1);
	}
	//중위순회(LVR)
	public static void inOrder(int v) {
		if(v>=N || tree[v]=='\u0000') return;
		//왼자탐색
		inOrder(v*2);
		System.out.print(tree[v]);
		//오자탐색
		inOrder(v*2+1);
	}
	//후위순회(LRV)
	//v : 현재 노드의 번호(인덱스)
	public static void postOrder(int v) {
		//의사코드로 T is not null
		//v가 전체 트리의 크기를 넘지 않았고, 값을 가지고 있는 지 확인
		//if문 내 조건을 나열하는 순서 중요하다!
		if(v<N && tree[v]!='\u0000') {
			//왼자 탐색 T.left
			postOrder(v*2);
			//오자 탐색 T.right
			postOrder(v*2+1);
			//방문처리
			System.out.print(tree[v]);
		}
	}
}
