import java.util.*;

// https://acmicpc.net/problem/10800

public class Main {

    static Ball[] balls;

    static class Ball implements Comparable<Ball> {
        int index, color, size;
        Ball(int index, int color, int size) {
            this.index = index;
            this.color = color;
            this.size = size;
        }
        @Override
        public int compareTo(Ball other) {
            if (this.size == other.size) {
                return this.color - other.color;
            }
            return this.size - other.size;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        balls = new Ball[N];
        for (int i = 0; i < N; i++) {
            int color = sc.nextInt();
            int size = sc.nextInt();
            balls[i] = new Ball(i, color, size);
        }

        Arrays.sort(balls);

        int[] result = new int[N];
        int[] colorSum = new int[N+1];
        int totalSum = 0;
        int j = 0;

        for (int i = 0; i < N; i++) {
            Ball ball = balls[i];

            while (balls[j].size < ball.size) {
                totalSum += balls[j].size;
                colorSum[balls[j].color] += balls[j].size;
                j++;
            }

            result[ball.index] = totalSum - colorSum[ball.color];
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < N; i++) {
            sb.append(result[i]).append('\n');
        }
        System.out.println(sb);
    }
}