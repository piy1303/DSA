package patterns;
public class pattern10 {
    public static void main(String[] args) {
                                    //                       
                                        //                         *   
                                        //                       *   *
                                    //                         *   *   *
                                    //                       *   *   *   *
                                //  






    int row=1;
    int n =4;
    int star =1;
    int out_space=n-1;
    

    while(row<=n){
        //space
        int i=1;
        while(i<=out_space){
            System.out.print("  ");
            i++;
        }

        //star
        int j = 1;
        while (j<=star) {
            System.out.print("* ");
            System.out.print("  ");
            j++;
        }

        System.out.println();
        row++;
        out_space--;
        star++;
    }
    }
    
}
