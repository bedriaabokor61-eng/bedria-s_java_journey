import java.util.Scanner;

public class calculatorcopy {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double num1, num2, result;
        int choice;

        System.out.print("Enter your first number: ");
        num1 = input.nextDouble();

        System.out.print("Enter your second number: ");
        num2 = input.nextDouble();

        System.out.println("Choose an operation:");
        System.out.println("1. Addition (+)");
        System.out.println("2. Subtraction (-)");
        System.out.println("3. Multiplication (*)");
        System.out.println("4. Division (/)");
        System.out.println("5. Modulus (%)");

        choice = input.nextInt();

        switch (choice) {
            case 1:
                result = num1 + num2;
                System.out.println("Operation: Addition");
                System.out.println(num1 + " + " + num2 + " = " + result);
                break;
            case 2:
                result = num1 - num2;
                System.out.println("Operation: Subtraction");
                System.out.println(num1 + " - " + num2 + " = " + result);
                break;
            case 3:
                result = num1 * num2;
                System.out.println("Operation: Multiplication");
                System.out.println(num1 + " * " + num2 + " = " + result);
                break;
            case 4:
                if (num2 != 0) {
                    result = num1 / num2;
                    System.out.println("Operation: Division");
                    System.out.println(num1 + " / " + num2 + " = " + result);
                } else {
                    System.out.println("Error: Cannot divide by zero");
                }
                break;
            case 5:
                result = num1 % num2;
                System.out.println("Operation: Modulus");
                System.out.println(num1 + " % " + num2 + " = " + result);
                break;
            default:
                System.out.println("Error: Invalid choice");
        }

        input.close();
    }
}
