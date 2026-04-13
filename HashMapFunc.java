import java.util.*;

public class HashMapFunc {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        String [] sender = new String[n];
        String [] receiver = new String[n];
        long [] timestamp = new long[n];
        double [] amount = new double[n];

        for(int i = 0; i< n; i++){
            System.out.print("Transaction"+ (i+1)+"(Sender Receiver Timestamp Amount)");
            sender[i] = in.next();
            receiver[i] = in.next();
            timestamp[i] = in.nextLong();
            amount[i] = in.nextDouble();
        }

        // rule 1 - Duplicate check using Hashmap

        HashMap<String, Integer> seen = new HashMap<>();

        for(int i = 0; i< n; i++){
            String key = sender[i] + "|" + receiver[i];
            if(seen.containsKey(key)){
                System.out.print("Error: Duplicate Transfer");
                return;
            }
            seen.put(key, i);
        }

        // Rule 2 - Fraud check
        for(int i = 1; i< n; i++){
            long diff = Math.abs(timestamp[i]- timestamp[i-1]);
            if(diff >60){
                System.out.println("Fraud Detected");
                return;
            }
        }
        // Rule 3 - all valid

        System.out.println("All Valid");
    }
}
