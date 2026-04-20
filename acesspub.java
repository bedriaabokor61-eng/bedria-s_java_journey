class person {
    private  String name = "bedria";
    private String lastname = "hashi";
    private int birth = 1996;
    private int age = 30;
    private String location = "parkland";
    public String country = "somalia";
    public String city = "mogadisho";
    public String hobby = "engineer";

}
public class acesspub{
    public static void main(String[] args) {
        person p = new person();
        System.out.println(p.name);
        System.out.println(p.lastname);
        System.out.println(p.birth);
        System.out.println(p.age);
        System.out.println(p.location);
        System.out.println(p.country);
        System.out.println(p.city);
        System.out.println(p.hobby);
    }
}
