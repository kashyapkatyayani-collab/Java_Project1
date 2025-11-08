package day10;
//object calling with parameter and return type, also print part is in the main method, that is why boolean x=obj.check (a,b,c);
//System.out.println(x); 

public class task2 {

	public static void main(String[] args) {
		int a=10,b=20, c=9;
		
task2user obj= new task2user();
boolean x=obj.check (a,b,c);
System.out.println(x);


	}

}
