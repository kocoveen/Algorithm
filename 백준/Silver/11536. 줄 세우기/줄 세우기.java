import java.util.*;
import java.util.stream.IntStream;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();
        List<String> original = new ArrayList<>();
        for (int i = 0; i < N; i++) {
            original.add(sc.next());
        }

        boolean isInc = IntStream.range(0, N - 1)
            .allMatch(i -> original.get(i).compareTo(original.get(i + 1)) < 0);

        boolean isDec = IntStream.range(0, N - 1)
            .allMatch(i -> original.get(i).compareTo(original.get(i + 1)) > 0);

        String s = "NEITHER";
        if (isInc) {
            s = "INCREASING";
        } else if (isDec) {
            s = "DECREASING";
        }
        System.out.println(s);
    }
}