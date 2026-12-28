import java.util.*;

public class Main {
    static List<String> original = new ArrayList<>();
    static List<String> increase, decrease;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();
        for (int i = 0; i < N; i++) {
            original.add(sc.next());
        }
        increase = new ArrayList<>(original);
        decrease = new ArrayList<>(original);

        increase.sort(Comparator.naturalOrder());
        decrease.sort(Comparator.reverseOrder());

        String s;
        if (original.equals(increase)) {
            s = "INCREASING";
        } else if (original.equals(decrease)) {
            s = "DECREASING";
        } else {
            s = "NEITHER";
        }
        System.out.println(s);
    }
}