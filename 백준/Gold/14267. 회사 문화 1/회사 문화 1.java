import java.util.*;

public class Main {
    static int n, m;
    static int[] managers;
    static int[] count;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        m = sc.nextInt();

        managers = new int[n+1];
        count = new int[n+1];

        for (int i = 1; i <= n; i++) {
            managers[i] = sc.nextInt();
        }

        for (int i = 0; i < m; i++) {
            int num = sc.nextInt();
            int w = sc.nextInt();
            count[num] += w;
        }

        for (int i = 2; i <= n; i++) {
            count[i] += count[managers[i]];
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 1; i <= n; i++) {
            sb.append(count[i]).append(" ");
        }
        System.out.print(sb);
    }
}