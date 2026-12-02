package methods;

import java.util.Scanner;

public class prime {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n= sc.nextInt();
        prime(n);
    }
    public static void prime(int n){
        int count =0;

         for(int i = 1 ; i<=n ;i++){
            int last = n%i;
            if (last == 0 ) {
                count++;
            }
         }
         if (count==2) {
            System.out.println("Prime");
         }
         else{
            System.out.println("Not Prime");
         }
    }
}
