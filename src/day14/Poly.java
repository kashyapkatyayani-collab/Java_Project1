package day14;

public class Poly {

    // Method with no parameter
    void A() {
        System.out.println("Method A with no arguments");
    }

    // Method with one int parameter
    void A(int a) {
        System.out.println("Method A with one int argument: " + a);
    }

    // Method with two int parameters
    void A(int a, int b) {
        System.out.println("Method A with two int arguments: " + a + ", " + b);
    }

    // Method with String and int parameters
    void A(String a, int b) {
        System.out.println("Method A with String and int arguments: " + a + ", " + b);
    }

    public static void main(String[] args) {
        Poly obj = new Poly();

        obj.A();                  // Calls method with no arguments
        obj.A(10);                // Calls method with one int argument
        obj.A(20, 30);            // Calls method with two int arguments
        obj.A("Hello", 40);       // Calls method with String and int arguments
    }
}
