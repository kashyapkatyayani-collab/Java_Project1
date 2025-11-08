package day7;
//dynamic call means no use of static
public class task3 {
	 String name="Katyayani";
	public static void main(String[] args) {
		
    task3 obj= new task3();//dynamic call
    obj.A1();//dynamic call
	}
    void A1()
    {
    System.out.println(name);
    }
}
