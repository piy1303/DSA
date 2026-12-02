package patterns;
public class pattern8 {

                                                        //           *  
                                                        //         * * * 
                                                        //       * * * * * 
                                                        //     * * * * * * * 
                                                        //   * * * * * * * * * 
    public static void main(String[] args) {
        int row=1;
        int n =5;
        int star =1;
        int space=5;

        while(row<=n){
            //space
            int i=1;
            while(i<=space){
                System.out.print("  ");
                i++;
            }
            //star
            int j = 1;
            while (j<=star) {
                System.out.print("* ");
            j++;
                
            }
            System.out.println();
            row++;
            space--;
            star+=2;
        }
    }
}
