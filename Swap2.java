// program to swap two no. without using third variable

import java.util.Scanner;
public class Swap2 {
    public static void main(String[] args) {
        int a, b;
        Scanner in= new Scanner(System.in);
        System.out.println("Enter two no.");
        a= in.nextInt();
        b= in.nextInt();
        System.out.println("Number before Swapping ");
        System.out.println(a);
        System.out.println(b);
        a = a+b;
        b= a-b;
        a= a-b;
        System.out.println("Number after Swapping ");
        System.out.println(a);
        System.out.println(b);
    }
}
