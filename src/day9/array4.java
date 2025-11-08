package day9;

public class array4 {

	public static void main(String[] args) {
		String phone[][] ={{"Samsung","Nokia"},{"Vivo","Apple"}};
		for(int i=0;i<phone.length;i++) {
			for(int j=0;j<phone.length;j++) {
				System.out.print(phone[i][j]+ "\t");
				
			}
			System.out.println(" ");
			
		}
	}
}