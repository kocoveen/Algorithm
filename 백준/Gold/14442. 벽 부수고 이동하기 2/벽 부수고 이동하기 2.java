import java.util.*;

public class Main {
    static class Point {
        int r, c, b, d;
        Point(int r, int c, int b, int d) {
            this.r = r;
            this.c = c;
            this.b = b; // 깬 횟수
            this.d = d; // 거리
        }
    }

    static int[] dr = {1, 0, -1, 0};
    static int[] dc = {0, 1, 0, -1};

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();
        int M = sc.nextInt();
        int K = sc.nextInt();

        boolean[][][] visit = new boolean[N][M][K+1];
        int[][] map = new int[N][M];
        for (int i = 0; i < N; i++) {
            String s = sc.next();
            for (int j = 0; j < M; j++) {
                map[i][j] = s.charAt(j) - '0';
            }
        }

        Queue<Point> q = new ArrayDeque<>();
        q.add(new Point(0, 0, 0, 1));
        visit[0][0][0] = true;
        while (!q.isEmpty()) {
            Point p = q.poll();
            if (p.r == N-1 && p.c == M-1) {
                System.out.print(p.d);
                return;
            }

            for (int i = 0; i < 4; i++) {
                int nr = p.r + dr[i];
                int nc = p.c + dc[i];
                if (nr < 0 || nc < 0 || nr >= N || nc >= M) continue;
                int nb = p.b + map[nr][nc]; // 벽이면 +1, 아니면 +0
                if (nb > K || visit[nr][nc][nb]) continue;
                q.add(new Point(nr, nc, nb, p.d+1));
                visit[nr][nc][nb] = true;
            }
        }
        System.out.println(-1);
    }
}