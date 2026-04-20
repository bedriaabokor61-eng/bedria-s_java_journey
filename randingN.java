public class randingN {
    public static void main(String[] args) {
        //Math.random() returns a random number between 0.0 (inclusive), and 1.0 (exclusive):
        System.out.println(Math.random());
        int randomNum = (int)(Math.random() *99); //0 to 99
        System.err.println(randomNum);
    }
}
