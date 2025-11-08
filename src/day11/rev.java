package day11;

public class rev {
    public static void main(String[] args) {
        
        String s = "Hello this is my class", Rev = "";
        char ch;
        int count = 0;

        for (int i = 0; i < s.length(); i++) {
            ch = s.charAt(i);
            Rev = ch + Rev;  // reverse logic
            //System.out.println(Rev);
            if (ch == ' ') { // checking spaces
                count++;
            }
        }

        System.out.println(Rev);   // prints reversed string
        System.out.println(count); // prints number of spaces
    }
}
