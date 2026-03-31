// program to take number and print sum of 1 to n factorial using nested while loop
import java.util.Scanner;
public class Factorial2 {
    public static void main(String[] args) {
        long fact =1, sum =0;
        Scanner in = new Scanner(System.in);
        System.out.println("Enter any number");
        int n = in.nextInt();
        int i = 1;
        while( i<= n){
            int j = i;
            while(j>=1){
                fact = fact*j;
                j--;
            }
            sum += fact;
            fact = 1; 
             i++;
        }
        
    
    System.out.println(sum);
    
    
}
}
