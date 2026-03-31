import java.util.*;

public class StarHash {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int countHash = 0, countStar = 0;
        String s = in.nextLine();
        char ch [] = s.toCharArray();
        for(int i =0; i< s.length(); i++){
            if(ch[i] =='*'){
                countStar ++;
            }else{
                countHash ++;
            }
        }
        System.out.print(countStar - countHash);
    }
}
