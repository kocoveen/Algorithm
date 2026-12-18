import java.util.*;

public class Main {
    static final int N, M, K, L;
    static final String target;
    static final char[][] board;
    static final int[][][] dp;
    static final int[] dr = {1, 0, -1, 0};
    static final int[] dc = {0, 1, 0, -1};

    static {
        Scanner sc = new Scanner(System.in);
        N = sc.nextInt();
        M = sc.nextInt();
        K = sc.nextInt();

        board = new char[N][M];
        for (int i = 0; i < N; i++) {
            board[i] = sc.next().toCharArray();
        }
        target = sc.next();
        L = target.length();


        dp = new int[N][M][L];
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < M; j++) {
                for (int k = 0; k < L; k++) {
                    dp[i][j][k] = -1;
                }
            }
        }
    }

    public static void main(String[] args) {
        int answer = 0;
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < M; j++) {
                if (board[i][j] != target.charAt(0)) continue;
                answer += dfs(i, j, 0);
            }
        }
        System.out.println(answer);
    }

    static int dfs(int r, int c, int idx) {
        if (idx == L-1) {
            return 1;
        }

        if (dp[r][c][idx] != -1) {
            return dp[r][c][idx];
        }

        dp[r][c][idx] = 0;
        for (int i = 0; i < 4; i++) {
            for (int k = 1; k <= K; k++) {
                int nr = r + dr[i] * k;
                int nc = c + dc[i] * k;
                if (nr < 0 || nr >= N || nc < 0 || nc >= M) continue;
                if (board[nr][nc] != target.charAt(idx+1)) continue;
                dp[r][c][idx] += dfs(nr, nc, idx+1);
            }
        }
        return dp[r][c][idx];
    }
}