import java.util.*;

public class Main {

    static Map<Long, Long> map = new HashMap<>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();

        long fun = getFun(N);
        System.out.println(fun);
    }

    // a + b >= 2 * sqrt(a * b)
    // ((a + b) / 2)^2 >= a * b
    static long getFun(long n) {
        if (n <= 1) {
            return 0;
        }

        if (map.containsKey(n)) {
            return map.get(n);
        }

        long a = n / 2;
        long b = n - a;
        long fun = a * b + getFun(a) + getFun(b);
        map.put(n, fun);
        return fun;
    }
}