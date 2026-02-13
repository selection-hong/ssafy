import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Solution {
	static int N;
	static boolean[] sel=new boolean[N];
	static int L;
	
	static int[][] ingr;
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		// 햄버거 가게 -> 재귀함수로 부분집합 구현

		int T = Integer.parseInt(br.readLine());
		for (int tc = 1; tc <= T; tc++) {
			StringTokenizer st = new StringTokenizer(br.readLine());
			int N = Integer.parseInt(st.nextToken());
			int L = Integer.parseInt(st.nextToken());
			
			st = new StringTokenizer(br.readLine());
			for(int i=0; i<N; i++) {
				
			}

		}
	}
	
	static void ham(int idx) {
		if(idx==N) {
			for(int i=0; i<N; i++) {
				
			}
		}
	}
	
	
	
}