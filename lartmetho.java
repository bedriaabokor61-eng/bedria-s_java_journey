
import java.util.Scanner;

public class lartmetho {
    public static void calculation() {
        int x = 44;
        int y = 3;
        System.out.println( "the total is " + x+y);
        System.out.println("the differrence is " + (x-y));
         System.out.println( "the product is " + x*y);
          System.out.println( "the quotient is " + x/y);
           System.out.println( "the remainder is " + x%y);
    }
    public static void main(String[] args) {
        Scanner myvalue  = new Scanner(System.in);
        System.out.println("enter your value one");
          int y = myvalue.nextInt();
            System.out.println("enter your value two");
        int x = myvalue.nextInt();

        System.out.println("your value one is " + y);
        System.out.println("your second value is " + x);

        calculation();
    
    }
    
}
