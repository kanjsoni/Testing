// wap program take no. and opetaor to perferm arithmatic operation 
import java.util.Scanner;
public class SwitchAO {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        double d1, d2;
        char op;
        System.out.println("Enter number  1 operator then number 2 like '2+7' ");
        d1= in.nextDouble();
        op = in.next().charAt(0);
        d2 = in.nextDouble();
        switch (op) {
            
            case '+':
                System.out.println("Sum of "+d1+ "and"+ d2+ " = "+ (double)(d1+d2));
                    
                break;
            case '-':
                System.out.println("Sub of "+d1+ "and"+ d2+ " = "+ (double)(d1-d2));
                        
                 break;
            case '*':
                System.out.println("Multiply of "+d1+ "and"+ d2+ " = "+ (double)(d1*d2));
                     
                break;
             case '/':
                if(d2!=0){
                System.out.println("Divide of "+d1+ "and"+ d2+ " = "+ (double)(d1/d2));
                }else{
                    System.out.println("Can't Divide by zero");
                } 
                    break;
                    case '%':
                    System.out.println("Module of "+d1+ "and"+ d2+ " = "+ (int)(d1%d2));
                        
                        break;
            default:
            System.out.println("Invalid Operator");
                break;
        }

    }
    
}
