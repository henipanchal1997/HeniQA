package day11;

public class StringPractice {

	public static void main(String[] args) {
		
		String s ="Heni";                 //String Literals//
		System.out.println(s);
		String s1 = new String ("Heni");  //String object//
		System.out.println(s1);
		System.out.println(s.length());
		System.out.println(s.concat("hello"));
		System.out.println(s.contains("H"));
		System.out.println(s.endsWith("i"));
		System.out.println(s1.replace('H', 'K'));
		System.out.println(s.replaceAll("Heni", "Krunal"));
		System.out.println(s.charAt(0));
		System.out.println(s.startsWith("e"));
		System.out.println(s.trim());
		System.out.println(s.isEmpty());
		System.out.println(s.toUpperCase());
		System.out.println(s.toLowerCase());
		
	}

	
}
