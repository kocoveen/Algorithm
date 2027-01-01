import java.util.*;

public class Main {

    static int MOD = 10_007;
    static int[][] pascal = new int[53][53];

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        if (N < 4) {
            System.out.println(0);
            return;
        }

        // 파스칼의 삼각형 초기화
        pascal[0][0] = 1;
        for (int i = 1; i <= 52; i++) {
            for (int j = 0; j <= i; j++) {
                if (j == 0 || j == i) pascal[i][j] = 1;
                else pascal[i][j] = (pascal[i-1][j-1] % MOD + pascal[i-1][j] % MOD) % MOD;
            }
        }

        int total = 0;
        int n = N / 4; // 개수
        for (int i = 1; i <= n; i++) {
            int fourcard = (pascal[13][i] % MOD * pascal[52-4*i][N-4*i] % MOD) % MOD;
            if (i % 2 == 1) {
                total = (total + fourcard) % MOD;
            } else {
                total = (total - fourcard + MOD) % MOD;
            }
        }
        System.out.println(total);
    }
}