
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import org.junit.jupiter.api.Test;

public class FizzBuzzTest {

    @Test
    void testDivisibleBy3() {
        assertEquals("Fizz", FizzBuzz.check(3));
        assertEquals("Fizz", FizzBuzz.check(6));
        assertEquals("Fizz", FizzBuzz.check(9));
    }

    @Test
    void testDivisibleBy5() {
        assertEquals("Buzz", FizzBuzz.check(5));
        assertEquals("Buzz", FizzBuzz.check(10));
        assertEquals("Buzz", FizzBuzz.check(20));
    }

    @Test
    void testDivisibleBy3And5() {
        assertEquals("FizzBuzz", FizzBuzz.check(15));
        assertEquals("FizzBuzz", FizzBuzz.check(30));
        assertEquals("FizzBuzz", FizzBuzz.check(45));
        assertEquals("FizzBuzz", FizzBuzz.check(90));
    }

    @Test
    void testNotDivisibleBy3Or5() {
        assertEquals("1", FizzBuzz.check(1));
        assertEquals("2", FizzBuzz.check(2));
        assertEquals("98", FizzBuzz.check(98));
    }

    @Test
    void testLoop1To100() {
        for (int i = 1; i <= 100; i++) {
            String expected;

            if (i % 3 == 0 && i % 5 == 0) {
                expected = "FizzBuzz";
            } else if (i % 3 == 0) {
                expected = "Fizz";
            } else if (i % 5 == 0) {
                expected = "Buzz";
            } else {
                expected = String.valueOf(i);
            }

            assertEquals(expected, FizzBuzz.check(i));
        }
    }

    @Test
    void testGenerate1To100() {
        List<String> result = FizzBuzz.generate1To100();

        assertEquals(100, result.size());
        assertEquals("1", result.get(0));
        assertEquals("Fizz", result.get(2));
        assertEquals("Buzz", result.get(4));
        assertEquals("FizzBuzz", result.get(14));
        assertEquals("Buzz", result.get(99));
    }
}
