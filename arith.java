/*

***Java User Input (Scanner)**
Java User Input
The Scanner class is used to get user input, and it is found in the java.util package.

To use the Scanner class, create an object of the class and use
 any of the available methods found in the Scanner class documentation. In our example,
 we will use the nextLine() method, which is used to read Strings:
*/
//import com.sun.jdi.Value;
import java.util.Scanner;

public class arith {
    public static void main(String[] args) {
        Scanner myvalue = new Scanner(System.in);
        int number;
        int x;
        System.out.println("enter your number 1");
        number = myvalue.nextInt();
        System.out.println("enter your number 2");
        x = myvalue.nextInt();
        System.out.println("your total is " + (number+x));
        System.out.println( "your difference is " +(number-x));
        System.out.println( "your product is " + number*x);
        System.out.println( "ÿour quotient is " + number/x);
        System.out.println( "your remainder is " + number%x);


    }
}
