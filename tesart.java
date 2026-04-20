
import java.util.Scanner;

public class tesart  {
    public static void calculation() {
        Scanner myvalue = new Scanner(System.in);
         System.out.println("enter your value one");
          int x = myvalue.nextInt();
            System.out.println("enter your value two");
        int y = myvalue.nextInt();
        int total = x +  y;
          //System.out.println("your value one is " + y);
        //System.out.println("your value two is " + x);
        System.out.println("your total is " + total);
    }
    public static void main(String[] args) {
    
        calculation();
    
    }
    
}
