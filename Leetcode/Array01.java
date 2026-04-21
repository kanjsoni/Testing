import java.util.*;

public class Array01 {
public static void main(String[] args) {
    // 1st method to create an array
    int[] x = {10,34,23,43};
    for(int i= 0; i< x.length; i++){
        System.out.print(x[i]+" ");
    }
    // 2nd method using new keyword
    Scanner in = new Scanner(System.in);
    int [] y= new int[5];
    for(int i = 0; i< 5; i++){
        y[i] = in.nextInt();
    }
    for(int i= 0; i<5; i++){
        System.out.print(y[i] + " ");
    }
}
}
