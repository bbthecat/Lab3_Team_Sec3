import java.util.ArrayList;
import java.util.List;

public class FizzBuzz {
    public static String convert(int n) {
        boolean fizz = FizzRule.isFizz(n), buzz = BuzzRule.isBuzz(n);
        if (fizz && buzz) return "FizzBuzz";
        if (fizz) return "Fizz";
        if (buzz) return "Buzz";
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
