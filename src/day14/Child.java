package day14;

class G_Par {
    void A() {
        System.out.println("G_Parent A");
    }
}

class Par extends G_Par {
    void A() {
        super.A();
        System.out.println("Parent A");
    }
}

public class Child extends Par {
    void A() {
        super.A();
        System.out.println("Child A");
    }

    public static void main(String[] args) {
        Child obj = new Child();
        obj.A();
    }
}