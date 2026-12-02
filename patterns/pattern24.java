package patterns;
public class pattern24 {

    /*
     
          1 
        1 2 1
      1 2 3 2 1
    1 2 3 4 3 2 1
  1 2 3 4 5 4 3 2 1
1 2 3 4 5 6 5 4 3 2 1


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
                if (j<star/2+1) {
                    o++;
                }
                else{
                    o--;
                }
                j++;
            
            
                
            }
            System.out.println();
            row++;
            space--;
            star+=2;
            
        }
    
        
       
    }
}
