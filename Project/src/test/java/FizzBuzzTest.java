import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.TestMethodOrder;
import org.junit.jupiter.api.MethodOrderer.OrderAnnotation;
import org.junit.jupiter.api.Order;

public class FizzBuzzTest {
    int[] numbers = new int[30];
    public void stepNum(){
        for (int i = 41; i <= 70; i++){
            numbers[i-41] = i;
        }
    }

    /* Testcase for num 41
    @Test
    @DisplayName("Test number 41")
    public void testNumber41() {
        stepNum();
        assertEquals("41", FizzBuzz.check(numbers[0]));
        System.out.println("\nTest number 41: " + FizzBuzz.check(numbers[0]) + "\n");
    }
    */

    @Test
    @DisplayName("Test divisible by 3")
    public void testDivisibleBy3() {
        assertEquals("Fizz", FizzBuzz.check(3));
        assertEquals("Fizz", FizzBuzz.check(6));
        assertEquals("Fizz", FizzBuzz.check(9));
    }

    @Test
    @DisplayName("Test divisible by 5")
    public void testDivisibleBy5() {
        assertEquals("Buzz", FizzBuzz.check(5));
        assertEquals("Buzz", FizzBuzz.check(10));
        assertEquals("Buzz", FizzBuzz.check(20));
    }

    @Test
    @DisplayName("Test divisible by both 3 and 5")
    public void testDivisibleBy3And5() {
        assertEquals("FizzBuzz", FizzBuzz.check(15));
        assertEquals("FizzBuzz", FizzBuzz.check(30));
        assertEquals("FizzBuzz", FizzBuzz.check(45));
        assertEquals("FizzBuzz", FizzBuzz.check(90));
    }

    @Test
    @DisplayName("Test not divisible by 3 or 5")
    public void testNotDivisibleBy3Or5() {
        assertEquals("1", FizzBuzz.check(1));
        assertEquals("2", FizzBuzz.check(2));
        assertEquals("98", FizzBuzz.check(98));
    }

    @Test
    @Order(1)
    @DisplayName("Test loop 1 to 100")
    public void testLoop1To100() {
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
            System.out.println("Test number " + i + ": " + FizzBuzz.check(i));
        }
    }

    @Test
    @DisplayName("Test number 71-100")
    public void testNumber1To10(){
        for(int i = 1; i <= 10; i++){
            String expected;
            if(i % 3 == 0 && i % 5 == 0){
                expected = "FizzBuzz";
            } else if(i % 3 == 0){
                expected = "Fizz";
            } else if(i % 5 == 0){
                expected = "Buzz";
            } else {
                expected = String.valueOf(i);
            }
            assertEquals(expected, FizzBuzz.check(i));
        }
    }

    @Test
    @DisplayName("Test cases 11-40")
    public void testCases11To40() {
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
    @DisplayName("Test number 41-70")
    public void testNumber41To70(){
        stepNum();
        for(int i = 0; i < numbers.length;i++){
            String expected;
            if(numbers[i]%3 == 0 && numbers[i]%5 == 0){
                expected = "FizzBuzz";
            } else if(numbers[i]%3 == 0){
                expected = "Fizz";
            } else if(numbers[i]%5 == 0){
                expected = "Buzz";
            } else {
                expected = String.valueOf(numbers[i]);
            }
            assertEquals(expected, FizzBuzz.check(numbers[i]));
        }
    }

    @Test
    @DisplayName("Test number 71-100")
    public void testNumber71To100(){
        for(int i = 71; i <= 100; i++){
            String expected;
            if(i % 3 == 0 && i % 5 == 0){
                expected = "FizzBuzz";
            } else if(i % 3 == 0){
                expected = "Fizz";
            } else if(i % 5 == 0){
                expected = "Buzz";
            } else {
                expected = String.valueOf(i);
            }
            assertEquals(expected, FizzBuzz.check(i));
        }
    }
}
