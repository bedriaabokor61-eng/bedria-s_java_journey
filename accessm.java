/*
In the example below, the class has one public attribute and one private attribute.

Think of it like real life:

public - a public park, everyone can enter
private - your house key, only you can use it

*/


 class world {
    public String country = "kenya";
    private  String city = "nairobi";
}

public class  accessm{
    public static void main(String[] args) {
        world w = new world();
        System.out.println(w.country);
        System.out.println(w.city);
    }
}
