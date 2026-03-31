import java.util.Scanner;
public class TransposeM {
    public static void main(String args[]){
        int a[][] = new int [2][2];
        Scanner in = new Scanner(System.in);
        System.out.print("Enter array data :");
        for (int i=0; i<=1; i++){
            for(int j=0; j<=1; j++){
                a[i][j] = in.nextInt();
            }
        }
        System.out.print("Array matrix: \n");
        for (int i= 0; i<= 1; i++){
            for(int  j=0; j<=i; j++){
                System.out.println(a[i][j]);

            }System.out.print("\n");
        }
        System.out.println("Transpose \n");
        for (int i= 0; i<=1; i++){
            for (int j=0; j<=1; j++){
                System.out.print(a[j][i] + "  ");
            }
            System.out.print("\n");
        }
    }
}