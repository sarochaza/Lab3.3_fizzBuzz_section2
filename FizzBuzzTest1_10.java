import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class FizzBuzzTest1_10 {
    @Test
    void test1() {
        assertEquals("1", FizzBuzz.check(1));
    }

    @Test
    void test2() {
        assertEquals("2", FizzBuzz.check(2));
    }

    @Test
    void test3() {
        assertEquals("Fizz", FizzBuzz.check(3));
    }

    @Test
    void test4() {
        assertEquals("4", FizzBuzz.check(4));
    }

    @Test
    void test5() {
        assertEquals("Buzz", FizzBuzz.check(5));
    }

    @Test
    void test6() {
        assertEquals("Fizz", FizzBuzz.check(6));
    }

    @Test
    void test7() {
        assertEquals("7", FizzBuzz.check(7));
    }

    @Test
    void test8() {
        assertEquals("8", FizzBuzz.check(8));
    }

    @Test
    void test9() {
        assertEquals("Fizz", FizzBuzz.check(9));
    }

    @Test
    void test10() {
        assertEquals("Buzz", FizzBuzz.check(10));
    }

}
