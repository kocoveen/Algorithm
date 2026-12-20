import java.util.*;

public class Main {
    static int n, k;
    static Set<String> set = new HashSet<>();
    static int[] nums;
    static boolean[] visit;
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        k = sc.nextInt();
        nums = new int[n];
        visit = new boolean[n];
        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }

        count(0, "");
        System.out.println(set.size());
        
    }

    static void count(int depth, String s) {
        if (depth == k) {
            set.add(s);
            return;
        }

        for (int i = 0; i < nums.length; i++) {
            if (visit[i]) continue;
            visit[i] = true;
            count(depth + 1, s + nums[i]);
            visit[i] = false;
        }
    }
}