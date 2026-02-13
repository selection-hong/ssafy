package day01;

import java.util.Scanner;

class Stack {
	char[] s = new char[100000];
	int top = -1;

	boolean push(char x) {
		if (isFull()) {
			System.out.println("자리가 없습니다.");
			return false;
		} else {
			s[++top] = x;
			return true;
		}
	}

	char pop() {
		if (isEmpty()) {
			System.out.println("요소가 없습니다.");
			return (char) 0;
		} else {
			return s[top--];
		}

	}

	boolean isFull() {
		if (top >= 99999) {
			return true;
		} else {
			return false;
		}

	}

	boolean isEmpty() {
		if (top == -1) {
			return true;
		} else {
			return false;
		}

	}
//	int getsum() {
//		int sum=0;
//		for(int i=0; i<=top;i++) {
//			sum+=s[i];
//		}
//		return sum;
//	}

}

class Solution {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		for (int tc = 1; tc <= 10; tc++) {
			int T = sc.nextInt();
			String input=sc.next();
			Stack st = new Stack();
			Stack st2 = new Stack();
			Stack st3 = new Stack();
			Stack st4 = new Stack();

			boolean a = true;
			for (int i = 0; i < T; i++) {
				char c = input.charAt(i);
				
				if (c == '(') {
					st.push(c);
				} else if (c == ')') {
					if (st.top == -1) {a=false; break;}
					st.pop();
				} 
				
				if (c == '<') {
					st2.push(c);
				} else if (c == '>') {
					if(st2.top== -1) {a=false; break;}
					st2.pop();
				}
				if (c == '[') {
					st3.push(c);
				} else if (c == ']') {
					if(st3.top == -1) {a=false; break;}
					st3.pop();
				} 
				if (c == '{') {
					st4.push(c);
				} else if (c == '}') {
					if (st4.top == -1) {a=false; break;}
					st4.pop();
				}

				
			}
			if (st.top >= 0 || st2.top >= 0 || st3.top >= 0 || st4.top >= 0) {
				a = false;
			}
			System.out.println("#" + tc + " " + a);
		}

	}
}