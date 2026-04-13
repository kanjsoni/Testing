import java.util.*;

public class SumofPrime {
    public static boolean isPrime(int num){
        if(num <=1)
            return false;
        for(int i =2; i*i<= num; i++ ){
            if(num% i == 0)
                return false;
        }
        return true;
    }

    public static int primeSum(int n){
        int sum = 0;
        int count = 0;
        for(int num = 2; count< n; num++){
            if(isPrime(num)){
                sum += num;
                count++;
            }
        }
        return sum;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int result = primeSum(n);
        System.out.print(result);
    }
}
