// count max no. of one in row

import java.util.*;

public class MatrixOnes {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int R = in.nextInt();
        int C = in.nextInt();
        int maxOnes = 0;
        int rowIndex =-1;
        int [][] M = new int[R][C];

        for(int i= 0; i<R; i++){
            int onesCount = 0;
            for(int j = 0; j< C; j++){
                M[i][j] = in.nextInt();
                if(M[i][j] == 1)
                    onesCount ++;
            }

            if(onesCount > maxOnes){
                maxOnes = onesCount;
                rowIndex = i+1;
            }
        }
        System.out.print(rowIndex);
    }
}
