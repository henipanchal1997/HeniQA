package day11;

public class RevPractice {
	public static void main(String[]arg ) {
		
		String s = "Heni", rev = " ";
		char ch;
		
		for (int i=0;i<s.length();i++)
		{  
			ch = s.charAt(i);
					rev= rev+ch;
					// System.out.println(ch);//
					 System.out.println(rev);
					
		}
	}
}
