import java.util.Scanner;

/**
 * Recursive program that accepts five integers and returns their product.
 * Refactored to separate input collection, validation, and result display.
 */
public class RecursiveProduct {

    static final int INPUT_SIZE = 5;

    // Calls the full recursive chain starting at index 0.
    public static int product(int[] numbers) {
        return product(numbers, 0);
    }

    // Recursive helper that multiplies numbers[index] by the product of remaining
    // elements.
    private static int product(int[] numbers, int index) {
        if (index == numbers.length - 1) {
            return numbers[index];
        }
        return numbers[index] * product(numbers, index + 1);
    }

    // Prompts user for a valid integer.
    private static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (scanner.hasNextInt()) {
                return scanner.nextInt();
            }
            System.out.println("  Invalid input. Please enter a whole number.");
            scanner.next();
        }
    }

    // Collects INPUT_SIZE from user and returns them as an array.
    private static int[] collectNumbers(Scanner scanner) {
        int[] numbers = new int[INPUT_SIZE];
        System.out.println("Enter " + INPUT_SIZE + " integers:");
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = readInt(scanner, "  Number " + (i + 1) + ": ");
        }
        return numbers;
    }

    // Prints input values and their computed product in a readable format.
    private static void displayResult(int[] numbers, int result) {
        StringBuilder expression = new StringBuilder();
        for (int i = 0; i < numbers.length; i++) {
            expression.append(numbers[i]);
            if (i < numbers.length - 1) {
                expression.append(" x ");
            }
        }
        System.out.println("\n" + expression + " = " + result);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] numbers = collectNumbers(scanner);
        int result = product(numbers);
        displayResult(numbers, result);
        scanner.close();
    }
}