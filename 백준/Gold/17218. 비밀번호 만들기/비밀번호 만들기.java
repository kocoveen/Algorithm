import java.util.*;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String a = sc.next();
        String b = sc.next();

        int[][] A = new int[a.length()+1][b.length()+1];
        for (int i = 1; i <= a.length(); i++) {
            char ca = a.charAt(i-1);
            for (int j = 1; j <= b.length(); j++) {
                char cb = b.charAt(j-1);
                if (ca == cb) {
                    A[i][j] = A[i-1][j-1] + 1;
                } else {
                    A[i][j] = Math.max(A[i-1][j], A[i][j-1]);
                }
            }
        }

        StringBuilder sb = new StringBuilder();
        int i = a.length();
        int j = b.length();

        while (i > 0 && j > 0) {
            if (a.charAt(i-1) == b.charAt(j-1)) {
                sb.append(a.charAt(i-1));
                i--;
                j--;
            } else if (A[i-1][j] > A[i][j-1]) {
                i--;
            } else {
                j--;
            }
        }

        System.out.println(sb.reverse().toString());
    }
}