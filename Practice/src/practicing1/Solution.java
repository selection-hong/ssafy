package practicing1;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Solution {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

		int T = Integer.parseInt(br.readLine());
		StringTokenizer st;
		for (int tc = 1; tc <= T; tc++) {
			st=new StringTokenizer(br.readLine());
			int N=Integer.parseInt(st.nextToken());
			
			int [][] arr= new int[N][N];
			for(int i=0; i<N; i++) {
				String a=br.readLine();
				for(int j=0;j<N;j++) {
//					arr[i][j]=Integer.parseInt(String.valueOf(a.charAt(j))); // StringTokenizer 를 안쓴다면 
					arr[i][j]=a.charAt(j)-'0';
				}
			}
			
			int sum=0;
			for(int i=0; i<N; i++) {
				int m=N/2-Math.abs(N/2-i);
				for(int j=N/2-m; j<=N/2+m; i++) {
					 sum+=arr[i][j];
				}
			}
			
			
			
		}
	}

}