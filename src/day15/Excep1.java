package day15;

public class Excep1 {
    public static void main(String[] args) {

        int a = 10, b = 0;

        // Example 1: Arithmetic Exception
        try {
            int c = a / b;
            System.out.println(c);
        } catch (Exception e) {
            System.out.println(e);
        }
}
}

