package assignment.assignment1;
/*
                       1 
                     2 3 2
                   3 4 5 4 3
                 4 5 6 7 6 5 4
*/
public class pattern_traingle {
    public static void main(String[] args) {
        int n = 8;
        int row = 1;
        int space = n-1;
        int count = 1;
        int ntp = 1;

        while (row <= n) {
        
            //spacee
            int i = 1;
            while (i++ <= space) {
                System.out.print("\t");

            }

            //print
            int j=0;
            int temp = count;
            while (j++ < ntp) {
                System.out.printf("%d\t",temp);

                if (j <= ntp/2) {
                    temp++;
                }

                else{
                    temp--;
                }
                
            }



            //next line prep
            ntp += 2;
            row++;
            space--;

            System.out.println();

        }




    }
}
