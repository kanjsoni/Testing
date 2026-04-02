import java.util.*;

public class Flower {
   public static String longestCommonPrefix(String[] s){
    StringBuilder result = new StringBuilder();
    Arrays.sort(s);
    char[] first = s[0].toCharArray();
    char[] last = s[s.length - 1].toCharArray();

    for(int i=0; i< first.length; i++){
        if(first[i] != last[1]){
            break;
        }
        result.append(first[i]);

    }
    return result.toString();
    }    
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        String a [] = new String[n];
        ArrayList<String>arr = new ArrayList<>();
        for(int i=0; i<n; i++){
            String str = in.next();
            arr.add(str);
        }
        String[] s = arr.toArray(new String[0]);
        System.out.println(longestCommonPrefix(s));
    }
}
