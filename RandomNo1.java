//program to generate random no. by the system and guess no. is same or not until the number match.
import java.util.Random;
import java.util.Scanner;
public class RandomNo1 {
public static void main(String[] args) {
    int n,i, rn= 0;
    Scanner in = new Scanner (System.in);
    Random rand = new Random();
    rn = rand.nextInt(10);
    System.out.println("enter any no. bet 1 to 10");
    while (true) {
        n= in.nextInt();
        if(n!= rn){
            System.out.println("Try Again");
            continue;
        }
        else{
            System.out.println("you are winner");
        }
    } 
}
    
}
