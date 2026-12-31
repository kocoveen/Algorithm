import java.util.*;

public class Main {

    static String[] names;
    static String[][] msgs;
    static List<String[]> list;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N;
        int n = 0;
        while ((N = sc.nextInt()) != 0) {
            names = new String[N];
            msgs = new String[N][N-1];
            for (int i = 0; i < N; i++) {
                String name = sc.next();
                names[i] = name;
                for (int j = 0; j < N-1; j++) {
                    msgs[i][j] = sc.next();
                }
            }

            list = new ArrayList<>();

            for (int i = 0; i < N; i++) {
                for (int j = 0; j < N-1; j++) {
                    if (Objects.equals(msgs[i][j], "N")) {
                        int index = (i - j - 1 + N) % N;
                        list.add(new String[]{names[index], names[i]});
                    }
                }
            }

            System.out.println("Group " + ++n);
            if (list.isEmpty()) {
                System.out.println("Nobody was nasty");
            } else {
                for (String[] name : list) {
                    System.out.println(name[0] + " was nasty about " + name[1]);
                }
            }
            System.out.println();
        }
    }
}