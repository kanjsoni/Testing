//program to print pattern using nested while loop like below
/*
 1
 2 3
 4 5 6
 7 8 9 10
 */

import java.util.Scanner;

public class Pattern2 {
    public static void main(String[] args) {
        int i, j, n, k=1;
        Scanner in = new Scanner(System.in);
        System.out.println("Enter value for n");
        n= in.nextInt();
        i=1;
        while(i<=n) {
            j=1;
            while( j<=i){
                System.out.print(k+ " ");
                k++;
                j++;

            }
            System.out.println();
            i++;

        }
    }
    
}
