package fizzbuzz;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

class FizzBuzzTest {

    @Test
    void numberNotDivisibleBy3Or5ReturnsItself() {
        assertEquals("1", FizzBuzz.convert(1));
        assertEquals("52", FizzBuzz.convert(52));
    }

    @Test
    void multiplesOf3ReturnFizz() {
        assertEquals("Fizz", FizzBuzz.convert(3));
        assertEquals("Fizz", FizzBuzz.convert(51));
    }

    @Test
    void multiplesOf5ReturnBuzz() {
        assertEquals("Buzz", FizzBuzz.convert(5));
        assertEquals("Buzz", FizzBuzz.convert(70));
    }

    @Test
    void multiplesOf3And5ReturnFizzBuzz() {
        assertEquals("FizzBuzz", FizzBuzz.convert(15));
        assertEquals("FizzBuzz", FizzBuzz.convert(90));
    }
}
