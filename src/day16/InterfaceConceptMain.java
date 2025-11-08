package day16;
//Class implementing interface
public class InterfaceConceptMain implements InterfaceConcept {

public static void main(String[] args) {
   InterfaceConceptMain obj = new InterfaceConceptMain();
   obj.Demo();
}

@Override
public void Demo() {
   System.out.println(a + b);  // prints 30
}
}