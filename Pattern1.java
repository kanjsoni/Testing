// program to print pattern like below to n numbers using nested for loop
/*
 1
 2 3
 4 5 6
 */

import java.util.Scanner;

public class Pattern1 {
    public static void main(String[] args) {
        int i, j, n, k=1;
        Scanner in = new Scanner(System.in);
        System.out.println("Enter value for n");
        n= in.nextInt();
        for(i=1; i<=n; i++){
            for(j=1; j<=i; j++){
                System.out.print(k+ " ");
                k++;

            }
            System.out.println();

        }
    }
    
}
