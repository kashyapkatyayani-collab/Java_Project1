package day5;

public class addno {

	int a=10;
	int b=20;
	
	//String name="abc";
		public static void main(String[] args) {
			
			addno obj=new addno ();//object calling and variable declaration in the main method
			obj.Add();
			obj.Sub();
			obj.Mul();

		}
	void Add()
	{
		int c=a+b; //calculation and display part in the user define method
	System.out.println("c="+c);
	
	}
	void Sub()
	{
		int d=a-b;
	System.out.println("d="+d);
	
	
	}
	void Mul()
	{
		int e=a*b;
	System.out.println("e="+e);
	
	}
	}
