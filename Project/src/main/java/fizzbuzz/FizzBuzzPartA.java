package fizzbuzz;

public class FizzBuzzPartA {
    public static String convert(int n) {
        if (n % 3 == 0) return "Fizz";
        return String.valueOf(n);
    }
}
