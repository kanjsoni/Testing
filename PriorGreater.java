import java.util.*;

public class PriorGreater {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        
        int [] arr = new int[n];

        for(int i= 0; i<n; i++){
            arr[i] = in.nextInt();
        }

        int maxi = arr[0];
        int cnt =1;

        for(int i =1; i<n; i++){
            if(maxi < arr[i]){
                cnt++;
                maxi = arr[i];
            }
        }

        System.out.print(cnt);
        }
    }
    

