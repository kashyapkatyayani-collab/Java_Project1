package day16;

public class task1 {

	public static void main(String[] args) {

        int a = 10;
        int arr[] = {1, 2, 3, 4, 5};
        for (int i = 0; i < 10; i++) 
        try {
           double c = a + arr[i];
            System.out.println(c);
      } catch (Exception e) {
           System.out.println(e);
       }
}
}