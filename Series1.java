public class Series1 {
    public static void main(String[] args) {
        int a= 0, b= 1, c=1;
        int d= 0, n;
        System.out.print(a+" " +b+" " +c+" ");
        for(int i= 0; i< 8; i++){
            d= a+b+c;
            a= b;
            b=c;
            c=d;
          System.out.print(d +" ");  
        }

    }   
}
