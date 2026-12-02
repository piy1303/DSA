package patterns;

import java.util.*;
public class Main {
  /*
                            1 
                          2 3 2 
                        3 4 5 4 3  
                      4 5 6 7 6 5 4 
                    5 6 7 8 9 8 7 6 5 
                      4 5 6 7 6 5 4 
                        3 4 5 4 3 
                          2 3 2 
                            1 
   */
    
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);

    int row=1;
    int n =sc.nextInt();
    int star =1;
    int space=n-1;
    int count=1;
      

    while (row<=2*n-1) {
      int i=1;
      while (i<=space) {
        System.out.print("  ");
        i++;
      }
    
      int j=1;
      int p =count;
      while (j<=star) {
        System.out.printf("%d ",p);
        if(j<=star/2){
            p++;
        }
        else{
            p--;
        }
        j++;
       
        
      }
      
      //mirror
      if(row<n){
        space--;
        star+=2;
        count++;
        
      }
      else{
        space++;
        star-=2;
        count--;
        
      }
      //next line
      row++;
      System.out.println();
    }
   
  
    }
}