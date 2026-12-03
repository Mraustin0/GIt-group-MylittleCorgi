package fizzbuzz;

import java.util.ArrayList;
import java.util.List;

public class FizzBuzzPartB {

    private static final int START = 51;
    private static final int END = 100;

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
        for (int i = START; i <= END; i++) {
            result.add(convert(i));
        }
        return result;
    }

    private static boolean isDivisibleBy(int n, int divisor) {
        return n % divisor == 0;
    }
}
