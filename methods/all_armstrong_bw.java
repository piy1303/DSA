package methods;

import java.util.Scanner;

public class all_armstrong_bw {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n =sc.nextInt();
        int m =sc.nextInt();
        arm(n, m);
    }
    public static void arm(int n , int m){
        
        

        for(int i= n ; i<=m ;i++){
            int count = digits(i);
            int sum=0;
            int j =i;
            while (j>0) {
            int last = j%10;
            sum += Math.pow(last, count);
               j = j/ 10;
            }
            if (sum==i) {
                System.out.printf("%d ",i);
            }
        }
    }

    public static int digits(int n){
        int count = 0;
       while (n>0) {
           n= n/10;
           count++;
       }
       return count;
   }
}
