import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        Map<String, Integer> map = new HashMap<>();
        for (int i = 0; i < n; i++) {
            String s = sc.next();
            int x = sc.nextInt();
            map.merge(s, x, Integer::sum);
        }

        for (int i : map.values()) {
            if (i == 5) {
                System.out.println("YES");
                return;
            }
        }
        System.out.println("NO");
    }
}