import java.util.*;

import javax.swing.plaf.basic.BasicInternalFrameTitlePane.SystemMenuBar;


public class NumberAdding {
    public static int minOperations( int p, int q, int r){
        if(p == q && q == r)
            return 0;
        List<Integer> arr = new ArrayList<>(Arrays.asList(p,q,r));
        Collections.sort(arr);
        int step = 0;

        while(true){
            arr.set(0, arr.get(0)+1);
            arr.set(1, arr.get(1)+1);
            arr.set(2, arr.get(2)-1);
            step++;
            if(arr.get(0).equals(arr.get(1))&& arr.get(1).equals(arr.get(2)))
                return step;
            Collections.sort(arr);
            if((arr.get(0).equals(arr.get(1)+1 == arr.get(2)) || (arr.get(1).equals(arr.get(2)) && arr.get(0)+1== arr.get(1))))
                return -1;
            System.out.print(step);
        
        }
    }
public static void main(String[] args) {
    Scanner in= new Scanner(System.in);
    int t = in.nextInt();
    while (t-- > 0) {
        int p = in.nextInt();
        int q = in.nextInt();
        int r = in.nextInt();

        int ans = minOperations(p, q, r);
    }
}

}
