package fizzbuzz;

import java.util.ArrayList;
import java.util.List;

public class FizzBuzzPartA {
    private static final int LAST = 50;

    public static String convert(int n) {
        if (n % 15 == 0) return "FizzBuzz";
        if (n % 3 == 0) return "Fizz";
        if (n % 5 == 0) return "Buzz";
        return String.valueOf(n);
    }

    public static List<String> generate() {
        List<String> result = new ArrayList<>();
        for (int i = 1; i <= LAST; i++) {
            result.add(convert(i));
        }
        return result;
    }
}
