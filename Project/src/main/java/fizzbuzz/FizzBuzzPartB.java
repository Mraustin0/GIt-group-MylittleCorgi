package fizzbuzz;

import java.util.ArrayList;
import java.util.List;

public class FizzBuzzPartB {

    private static final int START = 51;
    private static final int END = 100;

    public static String convert(int n) {
        return FizzBuzz.convert(n);
    }

    public static List<String> generate() {
        List<String> result = new ArrayList<>();
        for (int i = START; i <= END; i++) {
            result.add(convert(i));
        }
        return result;
    }
}
