/*
Java Arrays
Arrays are used to store multiple values in a single variable, instead of declaring separate variables for each value.

To declare an array, define the variable type with square brackets [ ]
***We have now declared a variable that holds an array of strings.
 To insert values to it, you can place the values in a comma-separated list, inside curly braces { }:


*/
public class larrays {
    public static void main(String[] args) {
        String[] towns = {" mombasa","kismayo","garissa","bosaso"};
        towns[0] = "wajer";
        System.out.println(towns[1]);
        System.out.println(towns[3]);
        System.out.println(towns.length);
    }
}
