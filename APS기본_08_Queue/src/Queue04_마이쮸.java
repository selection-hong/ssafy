import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;



public class Queue04_마이쮸 {
	static class Person{
		static int pNumber=1;
		int num; //사람의 번호
		int cnt; //가져갈 수 있는 마이쮸의 개수
		
		public Person() {
			this.num=pNumber++;
			this.cnt=1;
		}
		
		public Person(int num) {
			this.num=num;
			this.cnt=1;
		}
		public Person(int num, int cnt) {
			this.num=num;
			this.cnt=cnt;
		}

		
		@Override
		public String toString() {
			return "Person [num=" + num + ", cnt=" + cnt + "]";
		}
		
	}
	
	public static void main(String[] args) {
		 Scanner sc=new Scanner(System.in);
		 int T=sc.nextInt();
		 for(int tc=1; tc<=T; tc++) {
			 int ans=0;
			 
			 int N=sc.nextInt(); //이번에 나누어줄 마이쮸 개수
			 int pNum=1;
			 //	Q를 통한 관리
			 //1. 사람의 번호(int)
			 //2. 가져갈 수 있는 마이쮸 갯수(int)
//			 Queue<int []> q=new LinkedList<>();
			 Queue<Person> q=new LinkedList<>();
			 
			 //줄 한명 서게 하자 -> 1번 줄 서기
//			 q.offer(new Person());
			 q.offer(new Person(pNum++));
//			 q.offer(new Person(pNum++, 1));
			 
			 while(N>0) {
				 Person p=q.poll();
				 
				 N-=p.cnt;
				 p.cnt++;
				 q.offer(p);
				 // 위 아래 결과는 같지만 코드의 차이 -> 
//				 q.offer(new Person(p.num, p.cnt+1));
			 }
			 
			 
			 
			 System.out.println("#"+tc+" "+ans);
		 }// tc for
	}//main

}
