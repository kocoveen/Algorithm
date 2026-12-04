import java.util.*;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        int d = sc.nextInt();

        // 해싱 100001L * x + y 하나의 값이 좌표, 이 칸에 몇번째에 도달했는가는 value
        Map<Long, Integer> map = new HashMap<>();
        Deque<int[]> q = new ArrayDeque<>();
        q.add(new int[]{0, 0});
        map.put(0L, 0);

        while(!q.isEmpty()) {
            int[] p = q.remove();
            int cx = p[0];
            int cy = p[1];
            int dist = map.get(convert(cx, cy));

            if (cx == c && cy == d) {
                System.out.println(dist);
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

                long comp = convert(nx, ny);
                if (map.containsKey(comp)) continue;
                map.put(comp, dist + 1);
                q.add(new int[]{nx, ny});
            }
        }
        System.out.println(-1);
    }

    static long convert(int x, int y) {
        return 100001L * x + y;
    }
}