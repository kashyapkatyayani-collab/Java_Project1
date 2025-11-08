package day12;

public class thisKeyword {
    int a;
	thisKeyword(int a) //constructor
    {
    //a=a; //local variable
    this.a=a;// means globally define the a
    }
	void display() //user define method
	{
		System.out.println(a);// displayed the global variable a, before this keyword a is zero
	}
	public static void main(String[] args) {
		
		thisKeyword obj = new thisKeyword(10);
		obj.display();

	}

}
