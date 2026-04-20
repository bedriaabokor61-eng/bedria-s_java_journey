/*Compile-time errors occur when the program cannot compile due to syntax or type issues.
 Here are some examples */
public class Lerrors {
    public static void main(String[] args) {
        int x = 5;  // semicolon is messing
        System.out.println(x); // compile time errors

        System.out.println(myVar); //undifined variable

       // Runtime errors occur when the program compiles but crashes or behaves unexpectedly.
        
       int z = 10;
       int y = 0;
       int result = z/y;
       System.out.println(result); // devision by zero
       int[] numbers = {1,2,3};
       System.out.println(numbers[6]);  //array index out of bound

       //Logical errors happen when the code runs, but the result is not what you thought:

       int r = 12;
       int s = 2;
       int sum = r-s;
       System.out.println("x+y" + sum);


    }
}
