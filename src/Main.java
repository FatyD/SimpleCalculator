import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        boolean continueCalculation = true; // flag to control the loop

        System.out.println("===== Simple Java Calculator =====");

        while (continueCalculation) {
            // Ask user for numbers
            System.out.print("Enter the first number: ");
            double num1 = input.nextDouble();

            System.out.print("Enter the second number: ");
            double num2 = input.nextDouble();

            // Ask for operator
            System.out.print("Enter an operator (+, -, *, /): ");
            char op = input.next().charAt(0);

            double result;

            try {
                // Use switch for operation
                switch (op) {
                    case '+':
                        result = Calculator.add(num1, num2);
                        break;
                    case '-':
                        result = Calculator.subtract(num1, num2);
                        break;
                    case '*':
                        result = Calculator.multiply(num1, num2);
                        break;
                    case '/':
                        result = Calculator.divide(num1, num2);
                        break;
                    default:
                        System.out.println("Error: Invalid operator!");
                        continue; // skip rest of loop and ask again
                }

                // Show result
                System.out.println("Result: " + result);

            } catch (IllegalArgumentException e) {
                // Handle division by zero
                System.out.println(e.getMessage());
            }

            // Ask if user wants to calculate again
            System.out.print("Do you want to calculate again? (y/n): ");
            char choice = input.next().toLowerCase().charAt(0);

            if (choice != 'y') {
                continueCalculation = false;
                System.out.println("Thank you for using the calculator. Goodbye!");
            }

            System.out.println(); // blank line for readability
        }

        input.close();
    }
}
