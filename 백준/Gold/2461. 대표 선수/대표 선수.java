import java.util.*;

public class Main {
    static class Info {
        int c, a;
        Info(int c, int a) {
            this.c = c;
            this.a = a;
        }
    }

    static Info[] infos;
    static int[] count;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int M = sc.nextInt();
        int len = N * M;

        infos = new Info[len];
        count = new int[N];
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < M; j++) {
                infos[i * M + j] = new Info(i, sc.nextInt());
            }
        }
        Arrays.sort(infos, (i1, i2) -> i1.a != i2.a ? i1.a - i2.a : i1.c - i2.c);

        int unique = 0;         // 현재 구간에 포함된 서로 다른 반의 수
        int minDiff = Integer.MAX_VALUE;

        int l = 0, r = 0;
        while (r < len) {
            // r로 학생 추가
            if (count[infos[r].c] == 0) { unique++; }
            count[infos[r].c]++;
            r++;

            while (unique == N) {
                minDiff= Math.min(minDiff, infos[r-1].a - infos[l].a);

                count[infos[l].c]--;
                if (count[infos[l].c] == 0) { unique--; }
                l++;
            }
        }

        System.out.println(minDiff);
    }
}