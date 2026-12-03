import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class FizzBuzz {

    public static String check(int number) {
        if (number % 3 == 0 && number % 5 == 0) {
            return "FizzBuzz";
        }
        if (number % 3 == 0) {
            return "Fizz";
        }
        if (number % 5 == 0) {
            return "Buzz";
        }
        return String.valueOf(number);
    }

    public static List<String> generate1To100() {
        List<String> list = new ArrayList<>();
        for (int i = 1; i <= 100; i++) {
            list.add(check(i));
        }
        return list;
    }

    public static void main(String[] args) {
        /*for (String item : generate1To100()) {
            System.out.println(item);
        }*/
        Scanner scanner = new Scanner(System.in);
        System.out.println("กรอกตัวเลขทีละตัว (พิมพ์ q เพื่อออก):");

        while (scanner.hasNextInt()) {
            int number = scanner.nextInt();
            System.out.println("ผลลัพธ์: " + check(number));
        }

        scanner.close();
    }
}
