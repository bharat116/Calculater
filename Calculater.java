import java.util.Scanner;
class Addition {
    public int addition(int a, int b) {
        return a + b;
    }
}

class Division {
    public double divide(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("Division by zero is not allowed.");
        }
        return a / b;
    }
}

class Multiplication {
    public int multiply(int a, int b) {
        return a * b;
    }
}

class Subtraction {
    public int subtract(int a, int b) {
        return a - b;
    }
}

class Remender {
    public double remender(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("Division by zero is not allowed.");
        }
        return a % b;
    }
}

public class Calculater {
    public static void main(String[] args) {

        Addition  add= new Addition();
        Subtraction sub= new Subtraction();
        Multiplication mult= new Multiplication();
        Division div= new Division();
        Remender rem=new Remender();

        Scanner scanner = new java.util.Scanner(System.in);

        while (true) { 

            System.out.println("Welcome to the Mini Calculator!");
            System.out.print("Enter first number:");
            int num1 = scanner.nextInt();

            System.out.print("Enter second number:");
            int num2 = scanner.nextInt();

            System.out.println("Choose an operation: +, -, *, /, %");
            char operation = scanner.next().charAt(0);

            double result = 0;
            switch (operation) {
                case '+':
                    result = add.addition(num1, num2);
                    break;
                case '-':
                    result = sub.subtract(num1, num2);
                    break;
                case '*':
                    result = mult.multiply(num1, num2);
                    break;
                case '/':
                    result = div.divide(num1, num2);
                    break;

                case '%':
                    result = rem.remender(num1, num2);
                    break;
                default:
                    System.out.println("Invalid operation!");
                    return;
            }

            System.out.println("Result: " + result);

            // Ask the user if they want to continue
            System.out.println("Do you want to perform another calculation? (y/n):");
            char choice = scanner.next().charAt(0);
            if (choice != 'y' && choice != 'Y') {
                System.out.println("Exiting the calculator. Goodbye!");
                break;
            }
        }

        scanner.close();
    }
}

