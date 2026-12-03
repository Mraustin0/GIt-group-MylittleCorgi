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
}
