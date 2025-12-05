
package day5;

public class GCD {

public static void main(String[] args) {

        int n1 = 366, n2 = 60;

        int hcf = hcf(n1, n2);

 

        System.out.print("G.C.D of %d and %d is %d.");

    }

 public static int hcf(int n1, int n2)

    {

        if (n2 != 0)

            return hcf(n2, n1 % n2);

        else

            return n1;

    }
}

