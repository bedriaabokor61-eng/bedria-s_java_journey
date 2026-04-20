/*
Java Conditions and If Statements
Conditions and if statements let you control the flow of
 your program - deciding which code runs, and which code is skipped.

Think of it like real life: If it rains, take an umbrella. Otherwise, do nothing.

Every if statement needs a condition that results in true or false.

This means if statements work hand-in-hand with boolean values:

***Conditions and if statements let you control the flow of your 
program - deciding which code runs, and which code is skipped.

Think of it like real life: If it rains, take an umbrella. Otherwise, do nothing.

Every if statement needs a condition that results in true or false.

This means if statements work hand-in-hand with boolean values:
*/
import java.util.Scanner;

public class celseif {
    public static void main(String[] args) {
        Scanner myobj = new Scanner(System.in);
        System.out.println("enter hours ");
        int hours = myobj.nextInt();
        System.out.println("enter payment");
        int pay = myobj.nextInt();
        int sum = hours*pay;
        System.out.println("your total payment is " + sum);

        if (sum < 5000 ) {
           System.out.println("sum is less than the minimum ");
            
        }
        else if (sum >= 5000) {
            System.out.println("dedact 16 plus ");
            
        }
        else if (sum >= 50000) {
            System.out.println("deduc 16 plus");
            
        }

        }

}