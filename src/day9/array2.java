package day9;

public class array2 {

	public static void main(String[] args) {
		
		//int a[]= {1,2,3,4,5,6,7,8,9,10,11,12};
		//System.out.println(a.length);
		
		//System.out.println(s.length);
		
		
		String s[][]= {{"Samsung", "Nokia139"}, {"Vivo", "Apple"}};
		
		for (int i=0;i<s.length;i++)
		{
			
			for (int j=0;j<s.length;j++){
			
			System.out.print(s[i][j]+ "\t");
			}
		
		System.out.println("  ");
			}

	}
}
