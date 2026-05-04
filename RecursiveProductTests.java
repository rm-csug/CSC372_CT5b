/**
 * Test cases for RecursiveProduct program.
 */
public class RecursiveProductTests {

    public static void runTest(String label, int[] numbers, int expected) {
        int result = RecursiveProduct.product(numbers);
        String status = (result == expected) ? "PASS" : "FAIL";
        System.out.println(status + " | " + label);
        System.out.println("       Input: " + java.util.Arrays.toString(numbers));
        System.out.println("    Expected: " + expected);
        System.out.println("      Result: " + result);
        System.out.println();
    }

    public static void main(String[] args) {
        runTest("All positive numbers",
                new int[] { 1, 2, 3, 4, 5 }, 120);

        runTest("Contains a zero",
                new int[] { 3, 5, 0, 2, 4 }, 0);

        runTest("One negative number",
                new int[] { -2, 3, 4, 5, 1 }, -120);

        runTest("Two negative numbers",
                new int[] { -2, -3, 4, 5, 1 }, 120);

        runTest("All ones",
                new int[] { 1, 1, 1, 1, 1 }, 1);

        runTest("Larger values",
                new int[] { 10, 20, 30, 40, 50 }, 12000000);
    }
}