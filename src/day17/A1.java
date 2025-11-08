package day17;
import java.util.ArrayList;

public class A1 {
    public static void main(String[] args) {
        
        ArrayList<Integer> obj = new ArrayList<Integer>();
        obj.add(1);
        obj.add(20);
        obj.add(30);
        obj.add(40);
        obj.add(50);
        obj.add(100);
        
        System.out.println(obj);
        System.out.println(obj.get(1));//indexing
        System.out.println(obj.contains(10));//value
        System.out.println(obj.isEmpty());

        for (Integer i : obj) 
            System.out.println(i.toString());
    }
}