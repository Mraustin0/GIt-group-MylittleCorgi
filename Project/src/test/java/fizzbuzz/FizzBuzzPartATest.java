package fizzbuzz;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class FizzBuzzPartATest {
    @Test
    void numberNotDivisibleBy3Or5ReturnsItself() {
        assertEquals("1", FizzBuzzPartA.convert(1));
        assertEquals("2", FizzBuzzPartA.convert(2));
    }
}
