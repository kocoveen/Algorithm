import java.util.ArrayDeque;
import java.util.Queue;
import java.util.Scanner;

public class Main {
    static int T, H, W;
    static StringBuilder sb = new StringBuilder();

    static char[][] grid;
    static boolean[][] visit;
    static int[] dh = {1, 0, -1, 0};
    static int[] dw = {0, 1, 0, -1};

    static class Point {
        int h, w;
        Point(int h, int w) {
            this.h = h;
            this.w = w;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        T = sc.nextInt();
        while (T-- > 0) {
            H = sc.nextInt();
            W = sc.nextInt();

            grid = new char[H][W];
            visit = new boolean[H][W];
            for (int i = 0; i < H; i++) {
                String s = sc.next();
                grid[i] = s.toCharArray();
            }

            int count = 0;
            for (int i = 0; i < H; i++) {
                for (int j = 0; j < W; j++) {
                    if (!visit[i][j] && grid[i][j] == '#') {
                        bfs(i, j);
                        count++;
                    }
                }
            }
            sb.append(count).append("\n");
        }
        System.out.print(sb);
    }

    static void bfs(int r, int c) {
        Queue<Point> q = new ArrayDeque<>();
        visit[r][c] = true;
        q.add(new Point(r, c));
        while (!q.isEmpty()) {
            Point p = q.remove();
            for (int i = 0; i < 4; i++) {
                int nh = p.h + dh[i];
                int nw = p.w + dw[i];
                if (nh < 0 || nw < 0 || nh >= H || nw >= W) continue;
                if (visit[nh][nw]) continue;
                if (grid[nh][nw] == '.') continue;
                q.add(new Point(nh, nw));
                visit[nh][nw] = true;
            }
        }
    }
}