public class avaragequantity {
    public static void main(String[] args) {
        int qty[] = {20,34,45,56,67,70};
        float Sum  = 0;
        int length = qty.length;
        for ( int age : qty ) {
            Sum += age;
         }
        float avg = Sum /length;
            System.out.println("the avarage of quantity is " + avg);
            
    }
}
