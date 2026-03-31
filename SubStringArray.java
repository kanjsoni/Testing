import java.util.*;

public class SubStringArray {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String input = in.nextLine();

        if(input.startsWith("{" ) && input.endsWith("}")){
            input = input.substring(1, input.length()-1);
        }

        String [] s = input.split(",");
        ArrayList <Integer> arr = new ArrayList<>();
        for (String token : s){
            int num = Integer.parseInt(token);
            arr.add(num);
        }

        for(int i: arr){
            System.out.print(i+ " ");
        }
    }
}
