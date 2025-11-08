package day15;

public class Encp {
    int a;
    int b;
    public int getB() {
	return b;
}

public void setB(int b) {
	this.b = b;
}

	// Getter method
    public int getA () {
        return a ;
    }

    // Setter method
    public void setA(int a) {
        this.a = a;// local to global
    }
}
