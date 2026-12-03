import java.util.*;

public class Main {
    static int N;
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); 
        N = sc.nextInt();

        long[] arr = new long[N];
        for (int i = 0; i < N; i++) {
            arr[i] = sc.nextInt();
        }

        long sum = 0;
        for (int i = 0; i < N; i++) {
            sum += arr[i];
        }

        long ans = 0;
        for (int i = 0; i < N; i++) {
            ans += arr[i] * (sum - arr[i]);
        }

        System.out.print(ans / 2);
    }
}