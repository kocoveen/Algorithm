import java.util.*;
import java.util.stream.IntStream;

public class Main {

    static int[] colors;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int M = sc.nextInt(); // 색깔 종류

        colors = new int[M+1];
        for (int i = 1; i <= M; i++) {
            colors[i] = sc.nextInt();
        }

        int K = sc.nextInt(); // 뽑을 돌 개수
        int count = Arrays.stream(colors).sum();

        double answer = Arrays.stream(colors)
                    .filter(color -> color >= K)
                    .mapToDouble(color -> IntStream.range(0, K)
                                 .mapToDouble(j -> (double) (color - j) / (count - j))
                                 .reduce(1.0, (a, b) -> a * b)) // 각 색깔별 연속 뽑기 확률 곱셈
                    .sum(); // 모든 색깔의 확률 합산

        System.out.println(answer);

        // (C(m_1, K) + C(m_2, K) + ...) / C(M, K) ; sum_{i=1}^{m} m_i = M
        // 분모의 K!는 약분
        // (m_1 - K + 1) 부터 m_1까지 곱한 것을 (M - K + 1) 부터 M까지 곱한 것으로 나누면 됨
    }
}