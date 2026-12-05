import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] units = {1, 2, 5, 7};
        int[] dp = new int[n+1];
        for (int i = 1; i <= n; i++) {
            dp[i] = 100001;
        }

        for (int i = 1; i <= n; i++) {
            for (int unit : units) {
                if (i < unit) break;
                dp[i] = Math.min(dp[i], dp[i - unit] + 1);
            }
        }
        System.out.print(dp[n]);
    }
}