import java.io.*;
import java.util.*;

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

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());

        balls = new Ball[N];
        for (int i = 0; i < N; i++) {
            String[] tokens = br.readLine().split(" ");
            int color = Integer.parseInt(tokens[0]);
            int size = Integer.parseInt(tokens[1]);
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