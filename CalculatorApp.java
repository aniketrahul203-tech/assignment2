import java.util.Scanner;
class Calculator {


int add(int a, int b) {
        return a + b;
    }

    double add(double a, double b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }

    
    
    int subtract(int a, int b) {
        return a - b;
    }

    
    
    double multiply(double a, double b) {
        return a * b;
    }

    
    
    double divide(int a, int b) {
        try {
            return (double) a / b;
        } catch (ArithmeticException e) {
            System.out.println("Error: Divide by zero not allowed!");
            return 0;
        }
    }


}

class UserInterface {
    Scanner sc = new Scanner(System.in);
    Calculator calc = new Calculator();

    
    void performAddition() {
        System.out.println("Choose Addition Type:");
        System.out.println("1. Two Integers");
        System.out.println("2. Three Integers");
        System.out.println("3. Two Doubles");
        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                System.out.print("Enter two integers: ");
                int a = sc.nextInt();
                int b = sc.nextInt();
                System.out.println("Result: " + calc.add(a, b));
                break;

            case 2:
                System.out.print("Enter three integers: ");
                int x = sc.nextInt();
                int y = sc.nextInt();
                int z = sc.nextInt();
                System.out.println("Result: " + calc.add(x, y, z));
                break;

            case 3:
                System.out.print("Enter two double values: ");
                double d1 = sc.nextDouble();
                double d2 = sc.nextDouble();
                System.out.println("Result: " + calc.add(d1, d2));
                break;

            default:
                System.out.println("Invalid choice!");
        }
    }

    
    
    void performSubtraction() {
        System.out.print("Enter two integers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        System.out.println("Result: " + calc.subtract(a, b));
    }

    
    
    void performMultiplication() {
        System.out.print("Enter two double values: ");
        double a = sc.nextDouble();
        double b = sc.nextDouble();
        System.out.println("Result: " + calc.multiply(a, b));
    }

   
    
    void performDivision() {
        System.out.print("Enter two integers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        if (b == 0) {
            System.out.println("Error: Cannot divide by zero!");
        } else {
            System.out.println("Result: " + calc.divide(a, b));
        }
    }

    
    
    void mainMenu() {
        int choice;
        do {
            System.out.println("\n--- Calculator Menu ---");
            System.out.println("1. Addition");
            System.out.println("2. Subtraction");
            System.out.println("3. Multiplication");
            System.out.println("4. Division");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    performAddition();
                    break;
                case 2:
                    performSubtraction();
                    break;
                case 3:
                    performMultiplication();
                    break;
                case 4:
                    performDivision();
                    break;
                case 5:
                    System.out.println("Exiting... Thank you!");
                    break;
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 5);
    }
}



public class CalculatorApp {
    public static void main(String[] args) {
        UserInterface ui = new UserInterface();
        ui.mainMenu();
    }
}