package day13;
//inheritance:here, 3 classes are there, child that we have generated (always),
//rest one is parent and another one is grand parent

class GP
{
	int a=10, b=20;	
}

 class Par extends GP
{
	void demo1() 
	{
		System.out.println(a+b);
	}
}
class child extends Par {
void demo2() 
		{
		System.out.println(a-b);
		}
	public static void main(String[] args) {
	child obj= new child();
	obj.demo1();
	obj.demo2();
	
	}
}




