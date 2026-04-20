
import java.util.Scanner;

public class calculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double num1,num2;
        char operator;
        double result;
        System.out.println("enter your first number ");
        num1 = input.nextDouble();
        System.out.println("enter your second number ");
        num2 = input.nextDouble();
        System.out.println("choose operator(+,-,*,/,%)");
        operator = input.next().charAt(0);

        switch (operator) {
            case '+':
                result = num1+num2;
                System.out.println("result = " + result);
                break;
                case '-':
                    result = num1-num2;
                    System.out.println("result = "+ result);
                    break;
                    case '*':
                        result = num1*num2;
                        System.out.println("result = " +result);
                        break;
                        case '%':
                            result = num1%num2;
                            System.out.println("result = " + result);
                            
                            break;
            
                        case '/':
                          if (num2 != 0) {
                          result = num1/num2;
                            System.out.println("result = " + result);
                          }else {
                            System.out.println("Error: cannot divide by zero");
                          }
                            
                            break;
            
        }

    }
}
