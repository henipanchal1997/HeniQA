package day14;


class GP{                                //method ridding //

void a(int b)
{
	System.out.println(0);
}
}

class p extends GP{

void a(int b)                                          // argument pass in overridding method//
{
	System.out.println(1);
	super.a(1);
}
}

public class Methodoverridding extends p{
	
	void a(int b)
	{
		System.out.println(2);
		super.a(2);
	}
	
	
	public static void main(String[] args) {
		Methodoverridding obj =  new Methodoverridding();
		obj.a(1);

	}

}
