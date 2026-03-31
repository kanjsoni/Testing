//Program to take a string and replace all vowel from 1,2,3,4,5 resp.

import java.util.Scanner;

public class ReplaceString {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("enter any word");
        String s1 = in.next();

        
        StringBuilder s3 = new StringBuilder();
        System.out.println(s1);
        for(char s : s1.toCharArray()) { 
        switch (s) {
            case 'a':
               s3.append("1"); 
                break;
            case 'e':
            s3.append("2"); 
                break;
            case 'i':
            s3.append("3"); 
            break;
            case 'o':
            s3.append("4"); 
                break;
            case 'u':
            s3.append("5"); 
                break;
        
            default:
            s3.append(s);
                break;
        }
    }
System.out.println(s3);
    }
}
