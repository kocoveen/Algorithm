import java.util.*;

public class Main {

    static int R, C;
    static int Hr, Hc;
    static int[][] map;
    static char[][] sight;
    static Queue<Point> q = new ArrayDeque<>();

    static int[] dr = {1, 0, -1, 0};
    static int[] dc = {0, 1, 0, -1};

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        R = sc.nextInt();
        C = sc.nextInt();

        map = new int[R][C];
        for (int i = 0; i < R; i++) {
            String s = sc.next();
            for (int j = 0; j < C; j++) {
                map[i][j] = s.charAt(j) - 'a';
            }
        }

        sight = new char[R][C];
        for (int i = 0; i < R; i++) {
            for (int j = 0; j < C; j++) {
                sight[i][j] = '#';
            }
        }

        Hr = sc.nextInt() - 1;
        Hc = sc.nextInt() - 1;
        String cmd = sc.next();
        for (int i = 0; i < cmd.length(); i++) {
            char c = cmd.charAt(i);
            switch (c) {
                case 'W' -> placeWard(Hr, Hc);
                case 'U' -> Hr -= 1;
                case 'D' -> Hr += 1;
                case 'L' -> Hc -= 1;
                case 'R' -> Hc += 1;
            }
        }

        sight[Hr][Hc] = '.';
        for (int i = 0; i < 4; i++) {
            int nr = Hr + dr[i];
            int nc = Hc + dc[i];
            if (nr < 0 || nc < 0 || nr >= R || nc >= C) continue;
            sight[nr][nc] = '.';
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < R; i++) {
            sb.append(sight[i]).append("\n");
        }
        System.out.println(sb);
    }

    static void placeWard(int r, int c) {
        if (sight[r][c] == '.') return;
        int area = map[r][c];
        sight[r][c] = '.';
        q.add(new Point(r, c));
        while (!q.isEmpty()) {
            Point p = q.remove();
            for (int i = 0; i < 4; i++) {
                int nr = p.r + dr[i];
                int nc = p.c + dc[i];
                if (nr < 0 || nc < 0 || nr >= R || nc >= C) continue;
                if (map[nr][nc] != area) continue;
                if (sight[nr][nc] == '.') continue;
                sight[nr][nc] = '.';
                q.add(new Point(nr, nc));
            }
        }
    }

    static class Point {
        int r, c;
        Point(int r, int c) {
            this.r = r;
            this.c = c;
        }
    }
}