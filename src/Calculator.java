public class Calculator {

    // Add two numbers
    public static double add(double a, double b) {
        return a + b;
    }

    // Subtract two numbers
    public static double subtract(double a, double b) {
        return a - b;
    }

    // Multiply two numbers
    public static double multiply(double a, double b) {
        return a * b;
    }

    // Divide two numbers (handles division by zero)
    public static double divide(double a, double b) {
        if (b == 0) {
            throw new IllegalArgumentException("Error: Division by zero");
        }
        return a / b;
    }
}
