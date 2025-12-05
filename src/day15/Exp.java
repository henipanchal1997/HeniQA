package day15;

import graphql.parser.exceptions.ParseCancelledTooManyCharsException;

public class Exp {

	public static void main(String[] args) {
		   
		int a= 10 , b=0;
		
		try {
		int c = a/b;
		System.out.print(c);
				
		
	}
     catch(Exception e) {
    	  System.out.println(e);
	}

	}
}

