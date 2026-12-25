import java.util.*;

public class Main {
    static int N, M, J;
    static int[] pos;
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        N = sc.nextInt();
        M = sc.nextInt();
        J = sc.nextInt();
        pos = new int[J];
        for (int i = 0; i < J; i++) {
            pos[i] = sc.nextInt();
        }

        int l = 1;
        int r = M;
        int td = 0;
        for (int a : pos) {
            if (a > r) { // 사과가 바구니 오른쪽으로 떨어질 때
                int d = a - r;
                r = a;
                l += d;
                td += d;
            } else if (a < l) { // 사과가 바구니 왼쪽으로 떨어질 때
                int d = l - a;
                l = a;
                r -= d;
                td += d;
            }
        }
        System.out.println(td);
    }
}