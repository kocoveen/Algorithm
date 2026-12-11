import java.util.*;
import java.util.regex.Pattern;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.next();
        System.out.print(Pattern.matches("(100+1+|01)+", str) ? "SUBMARINE" : "NOISE");
    }
}