package day17;
import java.util.HashMap;

public class Mapexample1 {
    public static void main(String[] ars) {
        
        HashMap<String, String> obj = new HashMap<String, String>();
        obj.put("Id", "1");
        obj.put("Name", "Abc");

        System.out.println(obj.size());
        System.out.println(obj.containsKey("Id"));
        System.out.println(obj.containsValue("Abc"));
    }
}