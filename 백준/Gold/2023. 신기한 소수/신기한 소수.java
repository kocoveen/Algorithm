import java.util.Scanner;

public class Main {
    static int N;
    static StringBuilder sb = new StringBuilder();

    // 뒤에 붙일 수 있는 홀수 후보 (5는 5의 배수가 되므로 제외)
    // 뒤에 붙는게 2면 짝수라 소수가 아님.
    static int[] nextDigits = {1, 3, 7, 9}; 

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        N = sc.nextInt();

        // 1자리 소수인 2, 3, 5, 7부터 탐색 시작
        dfs(2, 1);
        dfs(3, 1);
        dfs(5, 1);
        dfs(7, 1);

        System.out.print(sb);
    }

    // num: 현재까지 만든 숫자, depth: 현재 자릿수
    static void dfs(int num, int depth) {
        // N자리에 도달하면 결과에 저장하고 종료
        if (depth == N) {
            sb.append(num).append('\n');
            return;
        }

        for (int digit : nextDigits) {
            int nextNum = num * 10 + digit;
            if (isPrime(nextNum)) {
                dfs(nextNum, depth + 1);
            }
        }
    }

    // 소수 판별
    static boolean isPrime(int num) {
        if (num < 2) return false;
        for (int i = 2; i * i <= num; i++) {
            if (num % i == 0) {
                return false;
            }
        }
        return true;
    }
}