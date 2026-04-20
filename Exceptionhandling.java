/*
Exception handling lets you catch and handle errors during runtime - so your program doesn't crash.

It uses different keywords:

The try statement allows you to define a block of code to be tested for errors while it is being executed.

The catch statement allows you to define a block of code to be executed, if an error occurs in the try block.

The try and catch keywords come in pairs:
*/
public class Exceptionhandling {
    public static void main(String[] args) {

        //If an error occurs, we can use try...catch to catch the error and execute some code to handle it:
        try {
              int[] myNumbers = {1,2,3};
        System.out.println(myNumbers[6]); //error
        } catch (Exception e) {
            System.out.println("something went wrong");
        } finally{
            System.out.println("the 'try catch' is finished");
        }
      
    }
}