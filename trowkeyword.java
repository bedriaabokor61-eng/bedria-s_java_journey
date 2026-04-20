/*
The throw statement allows you to create a custom error.

The throw statement is used together with an exception type. 
There are many exception types available in Java: ArithmeticException, FileNotFoundException,
 ArrayIndexOutOfBoundsException, SecurityException, etc:
*/

public class trowkeyword {
     static void checkAge(int age) {
        
        if (age < 21 ) {

         throw new ArithmeticException("acces denied - you must be 21 years old. ");
            
        } 
        else {
            System.out.println("acces granted - you are old enough");
        }

    }
     public static void main(String[] args) {
        checkAge( 18);
     }
    }

