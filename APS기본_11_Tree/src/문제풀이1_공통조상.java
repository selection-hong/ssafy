import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class 문제풀이1_공통조상 {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		int T = sc.nextInt();

		for (int tc = 1; tc <= T; tc++) {
			int V = sc.nextInt();
			int E = sc.nextInt();
			int a = sc.nextInt();
			int b = sc.nextInt();

			int[] parent = new int[V + 1];
			int[] left = new int[V + 1];
			int[] right = new int[V + 1];

			// E개의 간선 정보
			for (int i = 0; i < E; i++) {
				int p = sc.nextInt();
				int c = sc.nextInt();

				parent[c] = p;
				if (left[p] == 0) {
					left[p] = c;
				} else {
					right[p] = c;
				}
			}
			//a정점부터 root까지 탐색
			List<Integer> aList=new ArrayList<>();
			int pos=a;
			aList.add(pos);
			while(a!=1) {
				// position 부모로 이동
				pos=parent[pos];
				aList.add(pos);
			}
			//b정점부터 root까지 탐색
			List<Integer> bList=new ArrayList<>();
			int pos=b;
			bList.add(pos);
			while(b!=1) {
				// position 부모로 이동
				pos=parent[pos];
				bList.add(pos);
			}
//			System.out.println(aList);
//			System.out.println(aList);
			int i=aList.size()-1;
			int j=bList.size()-1;
			
			while(i>=0&&j>=0&&aList.get(i).equals(bList.get(j))) {
				i--;
				j--;
			}
			int answer=aList.get(i+1);
			
			
			System.out.println("#"+tc+" ");
		}

	}
}