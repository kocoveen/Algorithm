import java.util.*;

public class Main {
    static int T, n, k;
    static int[][][] dp;
    public static void main(String[] args) {
        // dp[n][k][bit]: 길이가 n, 인접한 비트 개수가 k, 마지막 비트가 bit(0 또는 1)인 경우의 수
        int[][][] dp = new int[101][100][2];

        // 초기값 설정 (길이가 1일 때)
        dp[1][0][0] = 1;
        dp[1][0][1] = 1;

        // 1. 최대 범위(n=100)까지 미리 DP 테이블 채우기
        for (int n = 2; n <= 100; n++) {
            for (int k = 0; k < n; k++) {
                // 마지막에 0이 오는 경우: 인접한 비트 수 변화 없음
                dp[n][k][0] = dp[n-1][k][0] + dp[n-1][k][1];
                // 마지막에 1이 오는 경우: 이전이 0이면 유지, 1이면 개수 1 증가
                dp[n][k][1] = dp[n-1][k][0] + (k > 0 ? dp[n-1][k-1][1] : 0);
            }
        }

        Scanner sc = new Scanner(System.in);
        T = sc.nextInt();

        while (T-- > 0) {
            n = sc.nextInt();
            k = sc.nextInt();

            System.out.println(dp[n][k][0] + dp[n][k][1]);
        }
    }
}