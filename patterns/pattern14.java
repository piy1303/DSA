package patterns;
public class pattern14 {

//     * * * * * 
//         * * * *
//             * * *
//                 * *
//                     *
//                 * *
//             * * *
//         * * * *
//     * * * * *
    public static void main(String[] args) {
        int row=1;
        int n =7;
        int star =n;
        int space=0;
        int STAR=2;
        int SPACE =n+1;

        while(row<=2*n-1){
            if (row<=n) {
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
            space+=2;
            star--;
            }
            else{
                int p=1;    
                while (p<=SPACE) {
                    System.out.print("  ");
                    p++;
                }
                int y=1;
                while (y<=STAR) {
                    System.out.print("* ");
                    y++;
                }
                System.out.println();
                row++;
                STAR++;
                SPACE-=2;
            }
            
        }
    }
    
}
