package fizzbuzz;

import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class FizzBuzzPartATest {
    @Test
    void numberNotDivisibleBy3Or5ReturnsItself() {
        assertEquals("1", FizzBuzzPartA.convert(1));
        assertEquals("2", FizzBuzzPartA.convert(2));
    }

    @Test
    void multiplesOf3ReturnFizz() {
        assertEquals("Fizz", FizzBuzzPartA.convert(3));
        assertEquals("Fizz", FizzBuzzPartA.convert(6));
    }

    @Test
    void multiplesOf5ReturnBuzz() {
        assertEquals("Buzz", FizzBuzzPartA.convert(5));
        assertEquals("Buzz", FizzBuzzPartA.convert(10));
    }

    @Test
    void multiplesOf3And5ReturnFizzBuzz() {
        assertEquals("FizzBuzz", FizzBuzzPartA.convert(15));
        assertEquals("FizzBuzz", FizzBuzzPartA.convert(30));
    }

    @Test
    void generateReturns50ItemsFrom1To50() {
        List<String> result = FizzBuzzPartA.generate();
        assertEquals(50, result.size());
        assertEquals("1", result.get(0));
        assertEquals("Fizz", result.get(2));
        assertEquals("FizzBuzz", result.get(14));
        assertEquals("Buzz", result.get(49));
    }
}
