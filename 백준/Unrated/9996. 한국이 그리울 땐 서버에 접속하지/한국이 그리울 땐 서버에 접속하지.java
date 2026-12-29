import java.util.*;
import java.util.regex.Pattern;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        String pattern = sc.next();

        int starIndex = pattern.indexOf('*');
        String prefix = pattern.substring(0, starIndex);
        String suffix = pattern.substring(starIndex + 1, pattern.length());
        int minLength = prefix.length() + suffix.length();

        while (N-- > 0) {
            String target = sc.next();
            if (target.length() >= minLength
                && target.startsWith(prefix)
                && target.endsWith(suffix)
               ) {
                System.out.println("DA");
            } else {
                System.out.println("NE");
            }
        }
    }
}