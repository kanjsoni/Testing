import java.util.Scanner;

public class XorHash {

    public static char fun (char [] arr, int n){
        char ans =0;
        for(int i=0; i<n; i++){
            ans^= arr[i];

        }
        return ans;
    }
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        char [] arr = new char[n];
        for(int i= 0; i<n; i++){
            arr[i] = in.next().charAt(0);
        }
        System.out.print(fun(arr, n));
    }
    
}
