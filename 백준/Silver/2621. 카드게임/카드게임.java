import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] cnt = new int[10];
        boolean flush = true;
        char firstColor = 0;
        int max = 0, min = 10;

        for (int i = 0; i < 5; i++) {
            char c = sc.next().charAt(0);
            int n = sc.nextInt();

            if (i == 0) firstColor = c;
            else if (c != firstColor) flush = false;

            cnt[n]++;
            max = Math.max(max, n);
            min = Math.min(min, n);
        }

        int n1 = 0, c1 = 0, n2 = 0, c2 = 0;
        for (int i = 9; i >= 1; i--) {
            if (cnt[i] > c1) {
                c2 = c1; n2 = n1; // 원래 수는 2등으로 밀려남
                c1 = cnt[i]; n1 = i;
            } else if (cnt[i] > c2) {
                c2 = cnt[i]; n2 = i;
            }
        }

        boolean straight = (c1 == 1) && (max - min == 4);

        int score;
        if (flush && straight) {
            score = 900 + max;
        } else if (c1 == 4) {
            score = 800 + n1;
        } else if (c1 == 3 && c2 == 2) {
            score = 700 + n1 * 10 + n2;
        } else if (flush) {
            score = 600 + max;
        } else if (straight) {
            score = 500 + max;
        } else if (c1 == 3) {
            score = 400 + n1;
        } else if (c1 == 2 && c2 == 2) {
            score = 300 + n1 * 10 + n2;
        } else if (c1 == 2) {
            score = 200 + n1;
        } else {
            score = 100 + max;
        }
        System.out.println(score);
    }
}