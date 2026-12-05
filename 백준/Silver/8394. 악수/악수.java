import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] A = new int[n+1];
        A[0] = 1;
        A[1] = 1;
        for (int i = 2; i <= n; i++) {
            A[i] = ((A[i-1] % 10) + (A[i-2] % 10)) % 10;
        }
        System.out.println(A[n]);
    }
}