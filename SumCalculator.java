import java.util.ArrayList;
import java.util.Scanner;

public class SumCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Integer> numbers = new ArrayList<>();

        System.out.println("Enter integers separated by spaces:");
        String inputLine = scanner.nextLine();  // Read the entire line of input
        String[] inputs = inputLine.split("\\s+");  // Split by spaces

        // Parse each string and store in ArrayList
        for (String str : inputs) {
            try {
                int num = Integer.parseInt(str); // Convert string to int (parsing)
                numbers.add(num); // Autoboxing: int -> Integer automatically
            } catch (NumberFormatException e) {
                System.out.println("Invalid number skipped: " + str);
            }
        }

        // Calculate sum using unboxing in enhanced for-loop
        int sum = 0;
        for (Integer number : numbers) {
            sum += number; // Unboxing: Integer -> int automatically
        }

        System.out.println("The total sum is: " + sum);
    }
}
