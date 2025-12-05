package day11;

public class Stringexample {

	public static void main(String[]arg ) {
		
		String s = "My name is Heni";
		String s2 = "HELLO";
		System.out.println("s = "+s);
		
		String s1 = new String ("My name is Heni");
		System.out.println("s1 = "+s1);
		
		//length
		
		System.out.println(s.length());
		System.out.println(s.concat("My name is Heni"));
		System.out.println(s.contains("n"));
		System.out.println(s.endsWith("i"));
		System.out.println(s.startsWith("m"));
		System.out.println(s.charAt(8));
		System.out.println(s.trim());
		System.out.println(s.replace("M" , "m"));
		System.out.println(s.toUpperCase());
		System.out.println(s.toLowerCase());
		System.out.println(s.toLowerCase());
		System.out.println(s.equals(s2));
		System.out.println(s==s2);
		
	}
}
