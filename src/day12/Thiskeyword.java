package day12;

public class Thiskeyword {
	int a;                                  //global variable//
	Thiskeyword (int a)                      //local variable//
	{
		this.a=a;                         //this keyword use for convert local to global//
	}
     void Display()                                   // this method is necessary to print//
     {
    	 System.out.print(a);
     }
 
       public static void main(String[] args) {             //main method necessary to excute code//
    	 Thiskeyword obj = new Thiskeyword(10);                   // this 10value is from local variable// 
    	 obj.Display();

	}

}
