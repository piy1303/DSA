package patterns;
public class pattern19 {

    /*
     
                1
              2 2 2
            3 3 3 3 3
          4 4 4 4 4 4 4
        5 5 5 5 5 5 5 5 5

     */
    public static void main(String[] args) {
        int row=1;
        int n =6;
        int star =1;
        int space=5;
        int o=1;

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
                System.out.printf("%d ",o);
            j++;
            
                
            }
            System.out.println();
            row++;
            space--;
            star+=2;
            o++;
        }
    }
}
