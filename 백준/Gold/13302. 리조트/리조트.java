import java.util.*;

public class Main {

    static final int INF = 1_000_000_000;

    static int N, M;
    static boolean[] blocked;
    static int[][] dp;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        N = sc.nextInt();
        M = sc.nextInt();

        blocked = new boolean[N+1];
        while (M-- > 0) {
            int day = sc.nextInt();
            blocked[day] = true;
        }

        dp = new int[N+1][105];
        for (int i = 0; i <= N; i++) {
            Arrays.fill(dp[i], -1);
        }

        System.out.println(solve(1, 0));
    }

    static int solve(int d, int c) {
        if (c < 0) return INF;
        if (d > N) return 0;
        if (dp[d][c] != -1) return dp[d][c];

        return dp[d][c] = min(
            // 1일 쿠폰 미사용, 못 가는 날이면 그냥 0
            solve(d + 1, c) + (blocked[d] ? 0 : 10000),

            // 1일 쿠폰 사용
            solve(d + 1, c - 3),

            // 3일 이용권
            solve(d + 3, c + 1) + 25000,

            // 5일 이용권
            solve(d + 5, c + 2) + 37000
        );
    }
    
    static int min(int... xs) {
        int x = INF;
        for (int i : xs) {
            x = Math.min(x, i);
        }
        return x;
    }
}