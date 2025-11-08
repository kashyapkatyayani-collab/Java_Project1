package day5;

public class swapdyn {
	int a= 10, b=20, c=0;
	public static void main(String[] args) {
		swapdyn obj=new swapdyn ();
		obj.swapdyn1();

	}
	void swapdyn1()
	{
		c=a;
		a=b;
		b=c;

	System.out.println(a);
	System.out.println(b);
}

}

//System.out.println("before swap");
//System.out.println("a="+a);
//System.out.println("b="+b);



/*
 * package stad_day5;
 * 
 * 
 * 
 * public class swappingwithdynamiccalling {
 * 
 * int a = 10; int b = 20; int temp = 0;
 * 
 * public static void main(String[] args) { swappingwithdynamiccalling obj = new
 * swappingwithdynamiccalling(); obj.swap(); }
 * 
 * void swap() { System.out.println("Before swapping: a = " + a + ", b = " + b);
 * 
 * temp = a; a = b; b = temp;
 * 
 * System.out.println("After swapping: a = " + a + ", b = " + b); } }
 */