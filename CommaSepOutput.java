import java.util.*;


public class CommaSepOutput {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt(); // Size of array
        int [] arr = new int[n]; //int array
        for(int i = 0; i< n; i++){
            arr[i] = in.nextInt();   
        }
        System.out.print(Arrays.toString(arr));
        // string array
        String [] arr2 = {"A","B", "C"};
        System.out.print("\n"+ String.join(",", arr2));
    }
}
