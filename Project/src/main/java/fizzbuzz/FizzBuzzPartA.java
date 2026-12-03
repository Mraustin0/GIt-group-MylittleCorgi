package fizzbuzz;

import java.util.ArrayList;
import java.util.List;

public class FizzBuzzPartA {
    private static final int LAST = 50;

    public static String convert(int n) {
        return FizzBuzz.convert(n);
    }

    public static List<String> generate() {
        List<String> result = new ArrayList<>();
        for (int i = 1; i <= LAST; i++) {
            result.add(convert(i));
        }
        return result;
    }
}
