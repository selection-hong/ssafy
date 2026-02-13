
public class String05_패턴매칭 {
	public static void main(String[] args) {
		String t="This iss a book";
		String p="iss";
		
		int N=t.length();
		int M=p.length();
		
		boolean find=false;
		for(int i=0; i<N-M+1; i++) {
			int cnt=0;
			for(int j=0;j<M;j++) {
				if(p.charAt(j)==t.charAt(j+1))
					cnt++;
			}
			if(cnt==M) {
				find=true;
				break;
			}
		}
		System.out.println(find);
	}
}
