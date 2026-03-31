package com.learning;
import java.util.Scanner;
public class arthmetic {
    public static void main(String[] args){
       Abc r = new Abc();
       r.add();
       r.sub();
    }
}
   class Abc {
       double a,b,c;
       public Abc() {
       Scanner ref = new Scanner(System.in);
       System.out.println( "Enter any two number :");
       a = ref.nextDouble();
       b = ref.nextDouble();
       }
       public void add()
       {
         c = a+b;
         System.out.println("Addition of two number is :"+ c);
       }
       public void sub()
       {
           if( a>b)
           {
               c = a-b;
               System.out.println("Subbtraction of two number is :"+c);
           }
           else{
           System.out.println("cannot subtract because a is less than b:");
       }
       }
   }




