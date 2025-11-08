package TRY1;

public class TASKME1 {
	int a=10, b=50, c=0;
	//static int a=10, b=50, c=0;
	public static void main(String[] args) {
		//int a=10, b=50, c=0;
		
		
		TASKME1 obj=new TASKME1();
		obj.A1();
				
	}
	void A1()
	{
		c=a;
		a=b;
		b=c;
System.out.println("a="+a);
System.out.println("b="+b);
	}

}
