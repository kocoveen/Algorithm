import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N1 = sc.nextInt();
        int N2 = sc.nextInt();
        char[] S1 = new char[N1];
        String s1 = sc.next();
        for (int i = 0; i < N1; i++) {
            S1[N1-1 - i] = s1.charAt(i);
        }

        char[] S2 = sc.next().toCharArray();
        int T = sc.nextInt();

        char[] S = new char[N1 + N2];

        for (int i = 0; i < S1.length; i++) {
            int wait = N1-1 - i; // 내 앞에 반대방향 개미가 오기까지 걸리는 시간 = 내 앞의 같은 방향 개미의 수
            int move = Math.min(N2, Math.max(0, T-wait)); // 이동거리는 max(T-wait, 0)인데 N2보다 클 수는 없음
            S[i + move] = S1[i];
        }

        // 비어 있는 칸('\u0000')에 S2를 순서대로 채워 넣기
        int idx = 0;
        for (int i = 0; i < N1 + N2; i++) {
            if (S[i] == '\u0000') {
                S[i] = S2[idx++];
            }
        }

        System.out.println(new String(S));
    }
}