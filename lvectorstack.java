import java.util.Vector;

public class lvectorstack {
    public static void main(String[] args) {
        Vector<String> vector = new Vector<>();

        // Adding elements
        vector.add("Apple");
        vector.add("Banana");
        vector.add("Cherry");
        vector.add("mango");
        vector.add("pinneapple");

        // Accessing elements
        System.out.println("First element: " + vector.get(0));
        System.out.println("third elemment is " + vector.get(3));

        // Iterating
        for (String fruit : vector) {
            System.out.println(fruit);
        }
    }
}

