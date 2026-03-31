import java.util.*;

public class CommaSeparateInput {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String input = in.nextLine();
        String ch[] = input.split(",");

        ArrayList<Integer>arr = new ArrayList<>();
        for(String token: ch){
            int num = Integer.parseInt(token);
            arr.add(num);
        }

        for(int a: arr){
            System.out.print(a +" ");
        }
    }
    
}
