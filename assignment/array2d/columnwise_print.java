package assignment.array2d;
import java.util.*;

public class columnwise_print {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);

        int n= sc.nextInt();
        int m= sc.nextInt();

        int[][] matrix = new int[n][m];

        for(int i =0 ;i<n;i++){
            for(int j =0; j<m;j++){
                matrix[i][j] = sc.nextInt();
            }
        }

        int index = 0;
        for(int row =0;row<n;row++){
            int temp = row%2;
            if (temp==0) {
                index = 0;
            }
            else{
                index=m-1;
            }
            for(int col =0; col<m;col++){
                System.out.print(matrix[index][row]);
                if (temp==0) {
                    index++;
                }
                else{
                    index--;
                }
            }
        }

    }
}
