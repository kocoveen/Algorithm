import java.util.*;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String S = sc.next();
        int N = sc.nextInt();

        Set<String> set = new HashSet<>();
        while (N-- > 0) {
            set.add(sc.next());
        }

        int len = S.length();
        // dp[i]: i~len의 문자열을 만들 수 있음. set에 i~len 문자열이 있다는 것이 아님
        boolean[] dp = new boolean[len + 1];
        dp[len] = true;

        for (int i = len; i >= 0; i--) {
            for (int j = i + 1; j <= len; j++) {
                // j 이후에 문자열을 만들 수 있고, i~j 구간이 set에 있다면
                if (dp[j] && set.contains(S.substring(i, j))) {
                    dp[i] = true;
                    break;
                }
            }
        }

        System.out.println(dp[0] ? 1 : 0);
    }
}