import java.util.*;
//k = no. of eatable banana
//n = no. of monkey
// j = no. of eatable peanuts
// m = total no. of banana
// p = total peanuts
// remember that the monkeys always eat Bananas and Peanuts, so there is no possibility of k and j having a value zero

public class MonkeyBanana {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int k = in.nextInt();
        int j = in.nextInt();
        int m = in.nextInt();
        int p = in.nextInt();

        int bananaEat = m/k;
        int remBanana = m%k;

        int peanutEat = p/j;
        int remPeanut = p%j;

        int leftMonkey = n-(bananaEat+peanutEat);

        if(remBanana != 0 || remPeanut != 0){
            System.out.println("Monkey left=" + (leftMonkey+1));
        }
    }
}
