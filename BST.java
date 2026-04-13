import java.util.*;



class CapacityToShipPackage{

    public static int leastweight(int [] arr, int n, int d){
        int max = Integer.MIN_VALUE, sum= 0;

        for(int ele: arr){
            max = Math.max(max, ele);
            sum += ele;
        }

        int lo = max, hi = sum, ans = sum;
        while(lo <= hi){
            int mid = lo+ (hi- lo)/2;
            if(days(mid,arr)<= d){
                hi = mid-1;
                ans = mid;
            }else{
                lo = mid+1;
            }
        }
        return ans;
    }

    public static int days(int capacity, int [] arr){
        int day = 0;
        int c = capacity;

        for(int ele: arr){
            if(c>=ele)
                c = ele;
            else{
                day++;
                c = capacity- ele;
            }
            
        }
        day++;
        return day;
    }
}

public class BST {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        
        int capacity = in.nextInt();
        int n = in.nextInt();
        int [] arr = new int[n];

        CapacityToShipPackage x1 = new CapacityToShipPackage();
        x1.days();
        x1.leastweightight(arr, n, n);

    }
}
