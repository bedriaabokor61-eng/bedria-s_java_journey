public class realL {
    public static void main(String[] args) {
        int myage = 26;
        int votingAge = 18;
        if (myage >= votingAge) {
            System.out.println("old enough to vote");
            
        }
        
        else {
            System.out.println("not old enough to vote");
        }
        System.out.println(myage);
        System.err.println(votingAge);
        System.out.println(myage >= votingAge);
    }
}
