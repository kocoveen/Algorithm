import java.util.*;

public class Main {

    static int[][] before, after;
    static int[] dr = {1, 0, -1, 0};
    static int[] dc = {0, 1, 0, -1};
    static int N, M;

    static class Point {
        int r, c;
        Point(int r, int c) {
            this.r = r;
            this.c = c;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        N = sc.nextInt();
        M = sc.nextInt();
        before = new int[N][M];
        after = new int[N][M];

        for (int i = 0; i < N; i++) {
            for (int j = 0; j < M; j++) {
                before[i][j] = sc.nextInt();
            }
        }
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < M; j++) {
                after[i][j] = sc.nextInt();
            }
        }

        Loop:
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < M; j++) {
                if (before[i][j] != after[i][j]) {
                    List<Point> points = bfs(new Point(i, j));
                    int num = after[i][j];

                    for (Point p : points) {
                        before[p.r][p.c] = num;
                    }
                    break Loop;
                }
            }
        }

        // 2. 변경 후 before와 after가 완전히 같은지 비교
        System.out.println(isSame() ? "YES" : "NO");
    }

    static boolean isSame() {
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < M; j++) {
                if (before[i][j] != after[i][j]) return false;
            }
        }
        return true;
    }

    static List<Point> bfs(Point start) {
        List<Point> infos = new ArrayList<>();
        infos.add(start);

        int num = before[start.r][start.c];

        Queue<Point> q = new ArrayDeque<>();
        boolean[][] visit = new boolean[N][M];
        q.add(start);
        visit[start.r][start.c] = true;

        while (!q.isEmpty()) {
            Point p = q.remove();
            for (int i = 0; i < 4; i++) {
                int nr = p.r + dr[i];
                int nc = p.c + dc[i];
                if (nr < 0 || nc < 0 || nr >= N || nc >= M) continue;
                if (visit[nr][nc]) continue;
                if (num != before[nr][nc]) continue;
                Point next = new Point(nr, nc);
                infos.add(next);
                q.add(next);
                visit[nr][nc] = true;
            }
        }
        return infos;
    }
}