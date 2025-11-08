package day17;

import java.net.Inet4Address;
import java.util.HashMap;
import java.util.Map;

public class Mapexample {

    public static void main(String[] args) {

        Map obj = new HashMap<String, String>();

        obj.put("Id", "1");
        obj.put("Name", "Abc");

        System.out.println(obj.size());
        System.out.println(obj.containsKey("Id"));
        System.out.println(obj.containsValue("1"));
    }
}
