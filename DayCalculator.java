import java.util.*;

public class DayCalculator {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter Day");
        String s = in.nextLine();
        System.out.println("Enter days");
        int a = in.nextInt();
        Map<String, Integer> dayMap = new HashMap<>();
        dayMap.put("monday", 6);
        dayMap.put("tuesday", 5);
        dayMap.put("wednesday", 4);
        dayMap.put("thursday", 3);
        dayMap.put("friday", 2);
        dayMap.put("saturday", 1);
        dayMap.put("sunday", 0);

        int ans = 0;

        if(a - dayMap.get(s)>1){
            ans = 1 + (a-dayMap.get(s))/7;
        }

        System.out.print(ans);
    }
}
