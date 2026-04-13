import java.util.*;

public class Armyposition {

    public static int count(int pos, int last, int n, int r, int end){
        if (pos == n){
            return (last == end)? 1:0 ;
        }

        int total = 0;
        for(int i = 1; i<= r; i++){
            if(i != last){// no adjacent same
                total += count(pos + 1, i, n, r,end);

            }
        }
        return total;
    }
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int r = in.nextInt();
        int end = in.nextInt();

        int result = count(1, 1, n, r, end);
    System.out.print(result);
    }
}
