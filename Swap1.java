public class Swap1 {
    public static void main( String args[]){
        int c = 9, d= 10;
        System.out.println("before swaping c =" +c);
        System.out.println("before swaping d =" +d);
        c = c+d;
        d = c-d;
        c= c-d; 
        System.out.println("after swaping c =" + c +" d = "+d);

    }
    
}
