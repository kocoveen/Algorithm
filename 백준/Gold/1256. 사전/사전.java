import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt(); // a
        int M = sc.nextInt(); // z
        long K = sc.nextLong();

        long[][] dp = new long[N+1][M+1];
        for (int i = 0; i <= N; i++) {
            for (int j = 0; j <= M; j++) {
                if (i == 0 || j == 0) {
                    dp[i][j] = 1;
                } else {
                    // 오버플로우 및 제한조건
                    dp[i][j] = Math.min(1_000_000_000L, dp[i-1][j] + dp[i][j-1]);
                }
            }
        }

        if (dp[N][M] < K) {
            System.out.println("-1");
            return;
        }
        
        StringBuilder sb = new StringBuilder();
        while (N > 0 && M > 0) {
            long count0First = dp[N-1][M]; // a가 맨 앞에 있을 때 사전의 개수를 세봤는데

            // K번째가 a가 맨 앞에 있을 때의 개수보다 작으면, 맨 앞이 0이란 소리
            if (K <= count0First) {
                sb.append('a');
                N--; // a 사용
            } else {
                sb.append('z');
                M--; // z 사용
                K -= count0First; // 다음에 찾을 때 a가 맨 앞에 있을 때를 전부 떼고 1이 맨 앞에 있을 때에서 찾아야 함.
            }
        }
        while (N-- > 0) sb.append('a');
        while (M-- > 0) sb.append('z');

        System.out.println(sb.toString());
    }
}