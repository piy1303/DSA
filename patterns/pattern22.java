package patterns;
public class pattern22 {
    /*


                            *                       * 
                            * *                   * *
                            * * *               * * *
                            * * * *           * * * *
                            * * * * *       * * * * *
                            * * * * * *   * * * * * *
                            * * * * * * * * * * * * *


     */
    public static void main(String[] args) {
        int n=9;
        int row=1;
        int star=1;
        int space=2*n-3;

        while (row<=n) {
            //star
            int i=1;
            while (i<=star) {
                System.out.print("* ");
                i++;
            }
            //space
            int j=1;
            while (j<=space) {
                System.out.print("  ");
                j++;
            }
            if(row==n){
                star--;
            }
            //star
            int k=1;
            while (k<=star) {
                System.out.print("* ");
                k++;
            }
            //next line
            space-=2;
            System.out.println();
            row++;
            star++;
        }
    }
}
