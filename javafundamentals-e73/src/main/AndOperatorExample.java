package main;

public class AndOperatorExample {

    public static void main(String[] args) {
        // Example 1: Logical AND (&&) with short-circuit behavior
        System.out.println("=== Logical AND (&&) Examples ===");

        boolean result1 = checkFirstCondition() && checkSecondCondition();
        System.out.println("Result of checkFirstCondition() && checkSecondCondition(): " + result1);

        System.out.println("\nWith false first condition (demonstrating short-circuit):");
        boolean result2 = returnFalse() && checkSecondCondition(); // Second method won't be called
        System.out.println("Result of returnFalse() && checkSecondCondition(): " + result2);

        // Example 2: Bitwise AND (&) with boolean operands (no short-circuit)
        System.out.println("\n=== Bitwise AND (&) with Boolean Operands ===");

        boolean result3 = checkFirstCondition() & checkSecondCondition();
        System.out.println("Result of checkFirstCondition() & checkSecondCondition(): " + result3);

        System.out.println("\nWith false first condition (no short-circuit):");
        boolean result4 = returnFalse() & checkSecondCondition(); // Second method WILL be called
        System.out.println("Result of returnFalse() & checkSecondCondition(): " + result4);

        // Example 3: Bitwise AND (&) with integer operands
        System.out.println("\n=== Bitwise AND (&) with Integer Operands ===");

        int a = 5; // Binary: 0101
        int b = 3; // Binary: 0011
        int c = a & b; // Binary: 0001 (decimal: 1)

        System.out.println(a + " (binary: " + Integer.toBinaryString(a) + ")");
        System.out.println(b + " (binary: " + Integer.toBinaryString(b) + ")");
        System.out.println(a + " & " + b + " = " + c + " (binary: " + Integer.toBinaryString(c) + ")");
    }

    private static boolean checkFirstCondition() {
        System.out.println("checkFirstCondition() called - returning true");
        return true;
    }

    private static boolean checkSecondCondition() {
        System.out.println("checkSecondCondition() called - returning true");
        return true;
    }

    private static boolean returnFalse() {
        System.out.println("returnFalse() called - returning false");
        return false;
    }
}
