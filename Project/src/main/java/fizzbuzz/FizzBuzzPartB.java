package fizzbuzz;

import java.util.ArrayList;
import java.util.List;

public class FizzBuzzPartB {

    public static String convert(int n) {
        if (isDivisibleBy(n, 15)) {
            return "FizzBuzz";
        }
        if (isDivisibleBy(n, 3)) {
            return "Fizz";
        }
        if (isDivisibleBy(n, 5)) {
            return "Buzz";
        }
        return String.valueOf(n);
    }

    public static List<String> generate() {
        List<String> result = new ArrayList<>();
        for (int i = 51; i <= 100; i++) {
            result.add(convert(i));
        }
        return result;
    }

    private static boolean isDivisibleBy(int n, int divisor) {
        return n % divisor == 0;
    }
}
