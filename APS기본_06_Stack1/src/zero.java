import java.io.*;
import java.util.*;

public class zero {
    public static void main(String[] args) throws IOException {
        // 1. 성능을 위해 Scanner 대신 BufferedReader 사용
        Scanner sc=new Scanner(System.in);
        int T = sc.nextInt();

        for (int tc = 1; tc <= T; tc++) {
            int K = sc.nextInt();
            
            // 2. 문제 조건에 맞는 최적 크기의 배열 선언 (최대 K개)
            int[] stack = new int[K];
            int top = -1;

            for (int i = 0; i < K; i++) {
                int num = sc.nextInt();
                
                // 3. 핵심 로직: 0이면 pop(top--), 아니면 push(++top)
                if (num == 0) {
                    if (top >= 0) top--; // 안전하게 언더플로우 방지
                } else {
                    stack[++top] = num;
                }
            }

            // 4. 합계 계산 (남아있는 요소들만)
            long sum = 0; // 큰 값을 대비해 long 권장
            for (int i = 0; i <= top; i++) {
                sum += stack[i];
            }

            System.out.println("#" + tc + " " + sum);
        }
    }
}
