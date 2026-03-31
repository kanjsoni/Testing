//program to add 5 no. using foreach loop 


import java.util.Scanner;

public class ForEach2 {
    public static void main(String[] args) {
        int i, sum=0;
        
        Scanner in = new Scanner(System.in);
        int x[]= new int [5];
        System.out.println("Enter five no.");
        for(i= 0; i<5; i++){
            x[i] = in.nextInt();
            System.out.println("no="+(i+1)+" "+x[i]);
        }
        for(int n1:x){
            sum += n1;
        }
        System.out.println("sum=" +sum);
        
    }
    
}
