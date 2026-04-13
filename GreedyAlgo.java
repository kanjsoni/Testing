import java.util.*;

public class GreedyAlgo {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Array length");
        int n = in.nextInt();
        System.out.println("Elements in array");
        int [] W = new int[n];
        for(int i = 0; i< n; i++){
            W[i] = in.nextInt();
        }
        System.out.println("Ballon Weight");
        int y = in.nextInt();

        System.out.println(countPeople(W,y));
    }

    public static int countPeople(int [] W, int y){
        
        Arrays.sort(W);
        int sum = 0;
        int count = 0;
        for(int i = 0; i<W.length; i++){
            if(sum + W[i] <= y){
                sum += W[i];
                count++;
            }else{
                break;
            }
        }
        return count;

    }
}
