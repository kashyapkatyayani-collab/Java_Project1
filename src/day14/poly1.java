package day14;
//method over loading
public class poly1 {

    // Method with no parameter
    void A() {
        System.out.println("Def");
    }

    // Method with one int parameter
    void A(int a) {
        System.out.println(a);
    }

    // Method with two int parameters
    void A(int a, int b) {
        System.out.println(a + b);
    }

    // Method with String and int parameters
    void A(String a, int b) {
        System.out.println(a);
        System.out.println(b);
    }

    public static void main(String[] args) {
        poly1 obj = new poly1();

        obj.A();              // Calls method with no arguments
        obj.A(19);            // Calls method with one int argument
        obj.A(10, 30);        // Calls method with two int arguments
        obj.A("Name", 20);    // Calls method with String and int arguments
    }
}
