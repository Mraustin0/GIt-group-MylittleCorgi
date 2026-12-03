package fizzbuzz;

import static org.junit.jupiter.api.Assertions.assertEquals;
import java.util.List;
import org.junit.jupiter.api.Test;

class FizzBuzzGenerateTest {

    @Test
    void generateReturns100Items() {
        List<String> result = FizzBuzz.generate();
        assertEquals(100, result.size());
    }

    @Test
    void generateStartsWithOneAndEndsWithBuzz() {
        List<String> result = FizzBuzz.generate();
        assertEquals("1", result.get(0));
        assertEquals("Buzz", result.get(99));
    }

    @Test
    void generateMatchesBothParts() {
        List<String> result = FizzBuzz.generate();
        assertEquals(FizzBuzzPartA.generate(), result.subList(0, 50));
        assertEquals(FizzBuzzPartB.generate(), result.subList(50, 100));
    }
}
