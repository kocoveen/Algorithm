import java.util.*;

public class Main {

    static int[][] picture = new int[101][101];

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int M = sc.nextInt();

        for (int i = 0; i < N; i++) {
            int sR = sc.nextInt();
            int sC = sc.nextInt();
            int eR = sc.nextInt();
            int eC = sc.nextInt();

            for (int r = sR; r <= eR; r++) {
                for (int c = sC; c <= eC; c++) {
                    picture[r][c]++;
                }
            }
        }

        int answer = 0;
        for (int r = 1; r <= 100; r++) {
            for (int c = 1; c <= 100; c++) {
                if (picture[r][c] > M) {
                    answer++;
                }
            }
        }
        System.out.print(answer);
    }
}
