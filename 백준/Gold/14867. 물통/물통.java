import java.util.*;

public class Main {

    static int[][] map;
    static boolean[][] visit;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        int d = sc.nextInt();

        map = new int[a+1][b+1];
        visit = new boolean[a+1][b+1];

        Deque<int[]> q = new ArrayDeque<>();
        q.add(new int[]{0, 0});
        visit[0][0] = true;

        while(!q.isEmpty()) {
            int[] p = q.remove();
            int cx = p[0];
            int cy = p[1];

            if (cx == c && cy == d) {
                System.out.println(map[cx][cy]);
                return;
            }

            for (int i = 0; i < 6; i++) {
                int nx = cx;
                int ny = cy;
                switch (i) {
                    case 0: nx = a; break; // F(X)
                    case 1: ny = b; break; // F(Y)
                    case 2: nx = 0; break; // E(X)
                    case 3: ny = 0; break; // E(Y)
                    case 4:                // M(x, y)
                        int mAB = Math.min(cx, b-cy);
                        nx -= mAB;
                        ny += mAB;
                        break;
                    case 5:                // M(y, x)
                        int mBA = Math.min(a-cx, cy);
                        nx += mBA;
                        ny -= mBA;
                        break;
                }

                if (visit[nx][ny]) continue;
                visit[nx][ny] = true;
                map[nx][ny] = map[cx][cy] + 1;
                q.add(new int[]{nx, ny});
            }
        }
        System.out.println(-1);
    }
}