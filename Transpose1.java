// transpose matrix 
import java.util.Scanner;
public class Transpose1 {
    public static void main(String[] args) {
      Scanner in = new Scanner(System.in);
      int row, col, i, j;
      System.out.println("Enter no. of rows");
      row= in.nextInt();
      System.out.println("Enter the no. of column");
      col= in.nextInt();
      int [][] m1 = new int [row][col];
      System.out.println("Enter elements in matrix");
      for(i=0; i<row; i++){
        for(j=0; j<col; j++){
            m1[i][j]= in.nextInt();
        }
      }
      row= m1.length;
      col= m1[0].length;
      int [][] t1 = new int[row][col];
      for(i=0; i<col; i++){
        for(j=0; j<row; j++){
            t1[i][j]= m1[j][i];
        }
      }
      System.out.println("original matrix");
      for(i=0; i<row; i++){
        for(j=0; j<col; j++){
            System.out.print("\t"+ m1[i][j]);
        }
        System.out.println();
      }
      
      System.out.println("\nTranspose Matrix");
      for(i=0; i<m1.length; i++){
        for(j=0; j< m1[0].length; j++){
            System.out.print(m1[i][j]+ "\t");
        }
        System.out.println();
      }
        
    }
    
}
