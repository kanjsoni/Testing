import java.util.*;


public class InputTake {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter the number of elements");
        int n = in.nextInt();

        ArrayList <Integer> arr = new ArrayList<>();

        // int [] arr = new int [n];
        for (int i= 0; i< n; i++){
            arr.add(in.nextInt()) ;
        }

        for(int a : arr){
            System.out.print(a +" ");
        }
    }
    
}
