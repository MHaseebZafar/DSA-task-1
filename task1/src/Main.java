import java.util.TreeSet;

public class Main {
    public static void main(String [] args){
        TreeSet<String> t = new TreeSet<>();
        t.add("Hamza");
        t.add("Ali");
        t.add("Basit");
        t.add("Ali");
        t.add("Zain");
        t.add("Rohan");
        t.add("Kiran");

        System.out.println(t);
        System.out.println(t.remove("Hamza"));
        System.out.println(t.remove("Hamza123"));
        System.out.println(t.first());
        System.out.println(t.last());
        System.out.println(t);
        System.out.println(t.subSet("Basit","Rohan"));
        System.out.println(t.contains("Hamza123"));


    }
}
