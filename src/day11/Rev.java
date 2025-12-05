package day11;

public class Rev {
	public static void main(String[]arg ) {
		String s = "Hello this is my class", rev=" ";
		char ch;
		int count = 0;
		   
		for(int i=0;i<s.length();i++)
		{
			
			
			ch = s.charAt(i);
			//System.out.printin(ch);
			rev = ch + rev;
			
			if(ch==' ')
			{
				count++;
			}
		}
		System.out.println(rev);
		System.out.println(count);
		
	}
	
}
		
		
		
		
		
	
