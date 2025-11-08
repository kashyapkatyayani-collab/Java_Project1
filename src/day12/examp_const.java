package day12;

public class examp_const {
	//default
	examp_const ()
	{
		int a=10, b=20;
		System.out.println(a>b);
	}
	
	//parameter
	examp_const (int a)
	{
		
		System.out.println(a);
	}
	
//main method		
public static void main(String[] args) {
			// classname objname = new constructorname();
			examp_const obj = new examp_const();
			examp_const obj1 = new examp_const(10);
		}
}


//constructor (special type of method only where class name method name are same, 
//auto call, no void and return, more than one constructor in one class 
//but name should be same as class,parameters will differ 
//(like int, String for different constructor: overloading concept)
//types: default-no argument, parameter-with argument )