package day15;

public class Excp {
    public static void main(String[] args) {

        //int a = 10, b = 0;

        // Example 1: Arithmetic Exception
        //try {
           // int c = a / b;
            //System.out.println(c);
      //  } catch (Exception e) {
           // System.out.println(e);
       // }

        // Example 2: Array Index Out of Bound Exception
        int arr[] = {1, 2, 3, 4, 5};// only 5 values given

        try {
            for (int i = 0; i < 10; i++) //loop is for 10 iteration
            {
                System.out.println(arr[i]);
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}