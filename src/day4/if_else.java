package day4;

public class if_else {

	    public static void main(String[] args) {

	        String name1 = "freya";
	        String name2 = "krunal";

	        // Compare strings lexicographically
	        int result = name1.compareTo(name2);

	        if (result > 0) {
	            System.out.println("freya is greater than krunal");
	        } else if (result < 0) 
	        {
	            System.out.println("freya is less than krunal");
	        } else {
	            System.out.println("freya and krunal are equal");
	        }
	    }

}