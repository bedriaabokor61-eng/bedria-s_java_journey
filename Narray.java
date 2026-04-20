/*
The new 
You can also create an array by specifying its size with new. This makes
 an empty array with space for a fixed number of elements, which you can fill later:
*/
public class Narray {
    public static void main(String[] args) {
      String[] days = new String[6]; // size 6 to fit all days
        days[0] = "monday";
        days[1] = "tuesday";
        days[2] = "wednesday";
        days[3] = "thursday";
        days[4] = "friday";
        days[5] = "saturday"; // corrected spelling too

        System.out.println(days[4]); // prints "friday"
         System.out.println(days[5]);
        
    }
}