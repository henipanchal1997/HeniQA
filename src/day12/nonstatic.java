package day12;

public class nonstatic {
	
	int x = 30, y = 20;
    int z = x + y;
	public static void main(String[]args) {
		
		nonstatic ns = new nonstatic();
		ns. a1();
	}
		void a1()
		{
			System.out.println(z);
			
		}
}
		