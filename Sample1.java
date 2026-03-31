public class Sample1 {
    public static void main(String[] args) {
        int n=5;
        for(int row= 0; row <=n; row++)
              {
                for(int space= 0; space<n-row; space++){
                    System.out.print(" ");
                }
                for(int col= row; col>=1; col--){
                    if((row+col)%2==0){
                        System.out.print("1");
                    }else{
                        System.out.print("0");
                    }
                }
                for(int col =2; col<=row; col++){
                    if((row+col)%2==0){
                        System.out.print("1");
                    }else{
                        System.out.print("0");
                    }
                }
                System.out.println();
              }
    }
    
}
