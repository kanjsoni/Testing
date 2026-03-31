// wap to check person is eligible for voting or not using parameterised constructor
import java.util.Scanner;
public class Voter {
   
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter your age");
        int a = in.nextInt();
        Eligilbe1 x1 = new Eligilbe1(a);
        x1.check();
    }
 }
class Voting {
    int age;
    Voting(int a){
       age= a;
    }
}
 class Eligilbe1 extends Voting {
    Eligilbe1(int age){
        super(age);
    }
    void check(){
        if(age>=18 && age<=60 ){
            System.out.println("You are eligible for voting");
        }
        else{
            System.out.println("You are not eligible");
        }
    }
 }
 