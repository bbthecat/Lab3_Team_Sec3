import java.util.ArrayList;
import java.util.List;

public class FizzBuzz {
    public static String convert(int n) {
        if (n % 3 == 0) return "Fizz";
        return String.valueOf(n);
    }

    public static List<String> generate() {
        List<String> out = new ArrayList<>();
        for (int i = 1; i <= 100; i++) out.add(convert(i));
        return out;
    }

    public static void main(String[] args) {
        generate().forEach(System.out::println);
    }
}
