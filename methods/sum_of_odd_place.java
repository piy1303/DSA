package methods;

import java.util.Scanner;

public class sum_of_odd_place {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        long n = sc.nextLong();
        
        check(n);
    }

    public static void check(long n){
        long count = digit(n);
        long co = 1;
        long odd = 0;
        long even = 0;

        
        if (count%2==0) {
            co++;
            while (n>0) {
                int last = (int) (n%10);
                if (co%2==0) {
                    even += last;
                    co++;
                }
                else{
                    odd += last;
                    co++;
                }
                n =n/10;
            }
        }    
        else{            
            while (n>0) {
                int last = (int) (n%10);
                if (co%2!=0) {
                    odd += last;
                    co++;
                }
                else{
                    even += last;
                    co++;
                }
                n =n/10;
            }
        }
           System.out.println(even);
           System.out.println(odd);
    }
    public static int digit(long n){

        long count = 0;
        while (n>0) {
            n = n/10;
            count++;
        }
        return (int) count;
    }
   
}
