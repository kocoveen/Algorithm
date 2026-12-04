import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();

        int answer = 0;
        Word A = new Word(sc.next());
        for (int i = 0; i < N-1; i++) {
            Word B = new Word(sc.next());

            if (Math.abs(A.length - B.length) > 1) {
                continue;
            }

            int diff = 0;
            for (int j = 0; j < 26; j++) {
                diff += Math.abs(A.count[j] - B.count[j]);
            }

            if (diff <= 2) {
                answer++;
            }
        }
        System.out.println(answer);
    }

    static class Word {
        int length;
        int[] count = new int[26];

        Word(String string) {
            length = string.length();
            for (char c : string.toCharArray()) {
                count[c - 'A']++;
            }
        }
    }
}