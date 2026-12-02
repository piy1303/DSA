package patterns;
public class pattern15 {/* 
                               * * * * * 
                             * * * *
                           * * *
                         * *
                       *
                         * *
                           * * *
                             * * * *
                                 * * * * *



*/


    public static void main(String[] args){

        int row=1;
        int n=5;
        int space=n-1;
        int star =n;
        int STAR =2;
        int SPACE = 1;


        while (row<=2*n-1) {

            if (row<=n) {
                //space
                int i=1;
                while (i<=space) {
                    System.out.print("  ");
                    i++;
                }
                //star
                int j=1;
                while (j<=star) {
                    System.out.print("* ");
                    j++;
                }
                System.out.println();
                star--;
                row++;
                space--;
            }

            else{

                //space
                int y=1;
                while (y<=SPACE) {
                    System.out.print("  ");
                    y++;
                }
                //star
                int k =1;
                while (k<=STAR) {
                    System.out.print("* ");
                    k++;
                }
                System.out.println();
                row++;
                STAR++;
                SPACE++;
            }
            
        }



    }
}
