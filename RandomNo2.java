//program to generate random no. by the system and guess no. is same or not .. 3 time 
import java.util.Random;
import java.util.Scanner;
public class RandomNo2 {
public static void main(String[] args) {
    int n, rn= 0;
    Scanner in = new Scanner (System.in);
    Random rand = new Random();
    rn = rand.nextInt(10);
    System.out.println("enter any no. bet 1 to 10");
   for(int x =0; x<3; x++)
     {
        n= in.nextInt();
        if(n== rn){
            System.out.println("Winner");
            break;
        }     
    } 
}
}
