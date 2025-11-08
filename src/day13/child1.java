package day13;
//parent/base/super
class P{
void demo ()
{
	  System.out.println("Parent");
}
}
//child/drived/ sub
public class child1 extends P{
      void demo1 ()
      {
    	  System.out.println("child");
      }
	public static void main(String[] args) {
		
child1 obj =new child1();
obj.demo();
obj.demo1();
	}
	
}



