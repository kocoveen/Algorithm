import java.util.*;

public class Main {
    static int N;
    static int[][] arr;
    static int[] max;
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        N = sc.nextInt();
        arr = new int[N][5];
        max = new int[N];
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < 5; j++) {
                arr[i][j] = sc.nextInt();
            }
        }

        for (int i = 0; i < N; i++) {
            backtracking(i, 0, 0, 0);
        }

        int maxScore = -1;
        int maxIndex = 0;
        for (int i = 0; i < N; i++) {
            if (maxScore <= max[i]) {
                maxScore = max[i];
                maxIndex = i;
            }
        }
        System.out.print(maxIndex+1);
    }

    static void backtracking(int n, int d, int start, int sum) {
        if (d == 3) {
            max[n] = Math.max(max[n], sum % 10);
            return;
        }
        for (int i = start; i < 5; i++) {
            backtracking(n, d+1, i+1, sum + arr[n][i]);
        }
    }
}
