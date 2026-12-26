import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        Set<String> cheese = new HashSet<>();
        while (n-- > 0) {
            String ingredient = sc.next();
            if (ingredient.endsWith("Cheese")) {
                cheese.add(ingredient);
            }

            if (cheese.size() >= 4) {
                System.out.print("yummy");
                return;
            }
        }
        System.out.print("sad");
    }
}