import java.util.Scanner;
public class PrimeNo1 {
    public static void main(String[] args) {
        Scanner in= new Scanner(System.in);
        int n, i, flag=0;
      System.out.println("Enter any number");
      n= in.nextInt();
      for(i=2; i<=n/2; i++){
        if(n%i==0){
            n++;
            i=1;
            flag=1;
            continue;
        }
      }
      if(flag==0){
        System.out.println("Your taken no. is Prime number "+n);

      }else{
        System.out.println("Nearet greater prime number is "+ n);
      }

    }
    
}
