// program to print table to 1 to n number using "Nested for loop"
import java.util.Scanner;
public class Table1 {
public static void main(String[] args) {
    int i, n, j ;
    Scanner in = new Scanner(System.in);
    System.out.println("Enter number till you want to print table");
    n= in.nextInt();
    for(i=1 ; i<=n; i++)
    {
        for(j=1; j<=10; j++)
        {
            System.out.println(i +" X "+j+ "= "+ i*j);
        }
    }

}
    
}
