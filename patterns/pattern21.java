package patterns;
public class pattern21 {

    /*
     
                      1 
                    1 2 3 
                  1 2 3 4 5 
                1 2 3 4 5 6 7 
              1 2 3 4 5 6 7 8 9 
            1 2 3 4 5 6 7 8 9 10 11 

     */
    public static void main(String[] args) {
        int row=1;
        int n =6;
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
            int o=1;
            while (j<=star) {
                
                System.out.printf("%d ",o);
            j++;
            o++;
            
                
            }
            System.out.println();
            row++;
            space--;
            star+=2;
            
        }
        

    }
}
