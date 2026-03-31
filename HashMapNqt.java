import java.util.*;


public class HashMapNqt {
    public static char fun(char [] arr, int n){
        HashMap<Character, Integer>mp = new HashMap<>();
        char ans = '\0';
        for(int i = 0; i< n; i++){
            mp.put(arr[i], mp.getOrDefault(arr[i], 0)+1);
        }

        for(int i =0; i< n; i++){
            if(mp.get(arr[i])== 1){
                ans = arr[i];
                break;
            }
        }
        return ans;
}
public static void main(String[] args) {
    Scanner in = new Scanner(System.in);
    int n = in.nextInt();
    char [] arr = new char[n];

    for(int i = 0; i < n; i++){
        arr[i] = in.next().charAt(0);
        System.out.print(fun(arr, n));

    }
}

}
