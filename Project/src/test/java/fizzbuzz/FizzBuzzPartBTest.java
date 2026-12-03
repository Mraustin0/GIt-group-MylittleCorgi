package fizzbuzz;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

class FizzBuzzPartBTest {

    @Test
    void convert52ReturnsNumberAsString() {
        assertEquals("52", FizzBuzzPartB.convert(52));
    }

    @Test
    void convert53ReturnsNumberAsString() {
        assertEquals("53", FizzBuzzPartB.convert(53));
    }

    @Test
    void convert51ReturnsFizz() {
        assertEquals("Fizz", FizzBuzzPartB.convert(51));
    }

    @Test
    void convert54ReturnsFizz() {
        assertEquals("Fizz", FizzBuzzPartB.convert(54));
    }
}
