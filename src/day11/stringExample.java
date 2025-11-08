package day11;

public class stringExample {
	 public static void main(String[] args) {
			String s = "Hello";
			String s1 = "Hell";
			System.out.println(s);
			//length
			System.out.println(s.length());		
			System.out.println(s.concat(" this is my java class"));		
			System.out.println(s.contains("H"));
			System.out.println(s.isEmpty());
			System.out.println(s.charAt(0));
			System.out.println(s.startsWith("h"));
			System.out.println(s.endsWith("o"));
			System.out.println(s.trim());
			System.out.println(s.replace("Hello", "A"));				
			System.out.println(s.toUpperCase());
			System.out.println(s.toLowerCase());		
			//== : operator 
			
			System.out.println(s=s1);
			System.out.println(s.equals(s1));
		}

	}
