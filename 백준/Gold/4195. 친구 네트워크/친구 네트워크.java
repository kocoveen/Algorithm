import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {
    static int T, F;
    static int[] parent;
    static int[] size;
    static Map<String, Integer> map = new HashMap<>();
    static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        T = sc.nextInt();
        while (T-- > 0) {
            map.clear();

            F = sc.nextInt();
            parent = new int[2 * F];
            size = new int[2 * F];
            for (int i = 0; i < 2*F; i++) {
                parent[i] = i;
                size[i] = 1;
            }

            int i = 0;
            while (F-- > 0) {
                String f1 = sc.next();
                String f2 = sc.next();
                if (!map.containsKey(f1)) {
                    map.put(f1, i++);
                }

                if (!map.containsKey(f2)) {
                    map.put(f2, i++);
                }

                int u = map.get(f1);
                int v = map.get(f2);
                sb.append(union(u, v)).append("\n");
            }
        }
        System.out.println(sb);
    }

    static int union(int a, int b) {
        a = find(a);
        b = find(b);
        if (a == b) return size[a];
        if (a > b) {
            int t = a;
            a = b;
            b = t;
        }
        parent[b] = a;
        size[a] += size[b];
        return size[a];
    }

    static int find(int a) {
        if (parent[a] == a) return a;
        return parent[a] = find(parent[a]);
    }
}