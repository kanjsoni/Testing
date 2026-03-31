import java.util.*;

public class LongestWord {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String longest = "";
        System.out.println("Enter words");
        String [] arr = in.nextLine().split(",");
        for(String word : arr){
            if(word.trim().length() > longest.length()){
                longest = word.trim();
            }
        }

        System.out.println(longest);
    }
}
