import java.util.*;

// https://acmicpc.net/problem/16173
public class Main {
    static int N;
    static int[][] map;
    static boolean[][] visit;
    static int[] dr = {1, 0};
    static int[] dc = {0, 1};
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        N = sc.nextInt();
        map = new int[N][N];
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                map[i][j] = sc.nextInt();
            }
        }
        visit = new boolean[N][N];
        Queue<Point> q = new ArrayDeque<>();
        q.add(new Point(0, 0));
        visit[0][0] = true;
        while (!q.isEmpty()) {
            Point p = q.poll();
            if (p.r == N-1 && p.c == N-1) {
                System.out.print("HaruHaru");
                return;
            }

            for (int i = 0; i < 2; i++) {
                int nr = p.r + dr[i] * map[p.r][p.c];
                int nc = p.c + dc[i] * map[p.r][p.c];
                if (nr >= N || nc >= N) continue;
                if (visit[nr][nc]) continue;
                q.add(new Point(nr, nc));
                visit[nr][nc] = true;
            }
        }
        System.out.print("Hing");
    }

    static class Point {
        int r, c;
        Point(int r, int c) {
            this.r = r;
            this.c = c;
        }
    }
}