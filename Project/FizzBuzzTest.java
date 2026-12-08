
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

    @Test
    void testCases11To40() {
        assertEquals("11", FizzBuzz.check(11));
        assertEquals("Fizz", FizzBuzz.check(12));
        assertEquals("13", FizzBuzz.check(13));
        assertEquals("14", FizzBuzz.check(14));
        assertEquals("FizzBuzz", FizzBuzz.check(15));
        assertEquals("16", FizzBuzz.check(16));
        assertEquals("17", FizzBuzz.check(17));
        assertEquals("Fizz", FizzBuzz.check(18));
        assertEquals("19", FizzBuzz.check(19));
        assertEquals("Buzz", FizzBuzz.check(20));
        assertEquals("Fizz", FizzBuzz.check(21));
        assertEquals("22", FizzBuzz.check(22));
        assertEquals("23", FizzBuzz.check(23));
        assertEquals("Fizz", FizzBuzz.check(24));
        assertEquals("Buzz", FizzBuzz.check(25));
        assertEquals("26", FizzBuzz.check(26));
        assertEquals("Fizz", FizzBuzz.check(27));
        assertEquals("28", FizzBuzz.check(28));
        assertEquals("29", FizzBuzz.check(29));
        assertEquals("FizzBuzz", FizzBuzz.check(30));
        assertEquals("31", FizzBuzz.check(31));
        assertEquals("32", FizzBuzz.check(32));
        assertEquals("Fizz", FizzBuzz.check(33));
        assertEquals("34", FizzBuzz.check(34));
        assertEquals("Buzz", FizzBuzz.check(35));
        assertEquals("Fizz", FizzBuzz.check(36));
        assertEquals("37", FizzBuzz.check(37));
        assertEquals("38", FizzBuzz.check(38));
        assertEquals("Fizz", FizzBuzz.check(39));
        assertEquals("Buzz", FizzBuzz.check(40));
    }

    @Test
    void testNumber41To70() {
        for (int i = 41; i <= 70; i++) {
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

}
