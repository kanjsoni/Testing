// program to print table to 1 to n number using "Nested while loop"
import java.util.Scanner;
public class Table2 {
public static void main(String[] args) {
    int i, n, j ;
    Scanner in = new Scanner(System.in);
    System.out.println("Enter number till you want to print table");
    n= in.nextInt();
    i=1;
    while( i<=n)
    {
        j=1;
        while( j<=10)
        {
            System.out.println(i +" X "+j+ "= "+ i*j);
            j++;
        }
        i++;
    }

}
    
}
