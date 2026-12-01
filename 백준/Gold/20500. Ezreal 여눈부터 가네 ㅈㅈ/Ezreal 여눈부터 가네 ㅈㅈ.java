import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int M = 1_000_000_007;

        if (N == 1) {
            System.out.println(0);
            return;
        }

        // 1과 5만 씀
        // 5의 배수 : 일의 자리가 5
        // 3의 배수 : 각 자리의 수의 합이 3의 배수

        // dp[i][j] : i자리 수 중에서 각 자릿수 합을 3으로 나눈 나머지가 j인 경우의 수
        // 예를 들면,
        // dp[2][0] 은 1 or 5를 쓴 2자리 중 각 자릿수의 합 % 3이 0이 되는 것. ex) 15, 51
        // dp[2][1] 은 1 or 5를 쓴 2자리 중 각 자릿수의 합 % 3이 1이 되는 것. ex) 55
        // dp[2][2] 은 1 or 5를 쓴 2자리 중 각 자릿수의 합 % 3이 2가 되는 것. ex) 11
        long[][] dp = new long[N+1][3];

        // 1자리 수 초기값: '1'(나머지 1), '5'(나머지 2)
        dp[1][1] = 1;
        dp[1][2] = 1;

        // N-1자리까지 1과 5를 붙이는 경우의 수 계산
        for (int i = 2; i < N; i++) {
            // 뒤에 '1'(나머지 1) 또는 '5'(나머지 2)를 붙이는 경우를 각각 더함
            dp[i][0] = (dp[i-1][1] + dp[i-1][2]) % M;
            dp[i][1] = (dp[i-1][2] + dp[i-1][0]) % M;
            dp[i][2] = (dp[i-1][0] + dp[i-1][1]) % M;
        }

        System.out.println(dp[N-1][1]);
    }
}