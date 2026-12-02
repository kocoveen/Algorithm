import java.util.*;

public class Main {
    static int N;
    static int[] populations;
    static List<Integer>[] graph;
    static int[][] dp;
    static boolean[] visit;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        N = sc.nextInt();

        populations = new int[N+1];
        for (int i = 1; i <= N; i++) {
            populations[i] = sc.nextInt();
        }

        // int[][] 메모리 초과 8bytes * 10000 * 10000 = 800 MB
        graph = new ArrayList[N+1];
        for (int i = 1; i <= N; i++) {
            graph[i] = new ArrayList<>();
        }

        for (int i = 0; i < N - 1; i++) {
            int u = sc.nextInt();
            int v = sc.nextInt();
            graph[u].add(v);
            graph[v].add(u);
        }

        // dp[i][1] += dp[n][0]
        // dp[i][0] = max(dp[n][0], dp[n][1])
        dp = new int[N+1][2];
        visit = new boolean[N+1];

        dfs(1);

        System.out.println(Math.max(dp[1][0], dp[1][1]));
    }

    static void dfs(int i) {
        visit[i] = true;
        dp[i][0] = 0;
        dp[i][1] = populations[i];

        for (int n : graph[i]) {
            if (visit[n]) continue;
            dfs(n);
            dp[i][0] += Math.max(dp[n][0], dp[n][1]);
            dp[i][1] += dp[n][0];
        }
    }
}