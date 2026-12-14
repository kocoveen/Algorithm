import java.util.*;

public class Main {
    static int[] dp;
    static final int M = 1_000_000_000;
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        dp = new int[N+1];
        dp[0] = 1;
        dp[1] = 1;

        for (int i = 2; i <= N; i++) {
            dp[i] = (dp[i-1] + (i % 2 == 0 ? dp[i/2] : 0) % M) % M;
        }
        System.out.print(dp[N]);
    }
}