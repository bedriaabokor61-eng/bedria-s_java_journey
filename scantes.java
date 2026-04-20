
import java.util.Scanner;

public class scantes {
    public static void main(String[] args) {
        Scanner myscore =  new Scanner(System.in);
        int math,english,kiswahili,social,science,business;
        int total;
        System.out.print("enter your math marks");
        math = myscore.nextInt();

        System.out.println("enter your english marks");
        english = myscore.nextInt();
         System.out.println("enter your kiswahili marks");
         kiswahili = myscore.nextInt();
          System.out.println("enter your social marks");
          social = myscore.nextInt();
           System.out.println("enter your science marks");
           science = myscore.nextInt();
            System.out.println("enter your business marks");
            business = myscore.nextInt();
            System.out.println("enter your total");
            total = myscore.nextInt();

            System.out.println("your math marks is " + math);
             System.out.println("your english marks is " + english);
              System.out.println("your kiswahili marks is " + kiswahili);
               System.out.println("your social marks is " + social);
                System.out.println("your science marks is " + science);
                 System.out.println("your business marks is " + business);
                  System.out.println("");
                  System.out.println("your total marks = " + total);
    }
}