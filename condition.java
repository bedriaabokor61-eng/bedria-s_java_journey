import java.util.Scanner;

public class condition {
    public static void main(String[] args) {
        Scanner myobj = new Scanner(System.in);
        System.out.println("enter hours ");
        int hours = myobj.nextInt();
        System.out.println("enter payment");
        int pay = myobj.nextInt();
        int sum = hours*pay;
        System.out.println("your total payment is " + sum);

        if (sum > 5000 ) {
           System.out.println("sum is great than the minimum ");
            
        }
        
        else {
            System.out.println("increase salary");
        }

    }
}
