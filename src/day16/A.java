package day16;

// Abstract class
abstract class Shape {
    abstract void Draw(); // abstract method (no body)
}

// Child (A) class that extends Shape
public class A extends Shape {
    // Implementing abstract method
    void Draw() {
        System.out.println("abstract concept");
    }

    // main method inside class A
    public static void main(String[] args) {
        A obj = new A(); // creating object of class A
        obj.Draw(); // calling implemented method
    }
}
