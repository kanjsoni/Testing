import java.util.*;

public class NumberRangeSum {

    public static int rangeSum(int i, int j){
            return (j*(j+1)/2) - (i*(i-1)/2);
        }
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int i = in.nextInt();
        int j = in.nextInt();
        if(i >= j || i<0 || j>= 10000){
            System.out.print("Invalid Input");
        }
        else{
            System.out.print(rangeSum(i,j));
        }


    }
    
    
}
