import java.util.*;

public class Main {
    static int N, K;
    static Integer[][] dp;
    static final int MOD = 1_000_000_003;
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        N = sc.nextInt();
        K = sc.nextInt();

        if (K > N/2) {
            System.out.println(0);
            return;
        }

        if (K == 1) {
            System.out.println(N);
            return;
        }

        dp = new Integer[N+1][K+1]; // N명 중 K명을 뽑을 때
        int answer = (choose(N-1, K) % MOD + choose(N-3, K-1) % MOD) % MOD; // N 안 뽑기 + N 뽑기
        System.out.println(answer);
    }

    static int choose(int n, int k) {
        // k가 0일 때 nC0 = 0;
        if (k == 0) return 1;
        // 남은 칸으로 k개를 인접하지 않게 뽑는 것이 불가능한 경우
        if (n <= 0 || n < 2 * k - 1) return 0;
        if (dp[n][k] != null) {
            return dp[n][k];
        }

        return dp[n][k] = (choose(n-1, k) % MOD + choose(n-2, k-1) % MOD) % MOD; // N 안 뽑기 + N 뽑기
    }
}