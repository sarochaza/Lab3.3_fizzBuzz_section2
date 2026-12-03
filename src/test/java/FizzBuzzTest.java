import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.assertEquals;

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
            System.out.println("\nTest number " + numbers[i] + ": " + FizzBuzz.check(numbers[i])+ "\n");
        }
    }
}
