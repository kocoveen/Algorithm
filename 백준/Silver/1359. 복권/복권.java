import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int M = sc.nextInt();
        int K = sc.nextInt();

        double count = 0;
        for (int k = K; k <= M; k++) {
            // 일치하는 수 (k), 전체 꽝 개수 (N - M), 뽑을 꽝 수 (M - k)
            if (N - M >= M - k) {
                count += combination(M, k) * combination(N - M, M - k);
            }
        }
        System.out.println(count / combination(N, M));
    }

    static double combination(int n, int m) {
        int numerator = 1, denominator = 1;
        for (int i = n; i > n-m; i--) {
            numerator *= i;
        }

        for (int i = 1; i <= m; i++) {
            denominator *= i;
        }

        return numerator / denominator;
    }
}