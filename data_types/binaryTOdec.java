package data_types;

import java.util.Scanner;

public class binaryTOdec {
    public static void main(String[] args) {
        
       Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(deci(n));
    }
    public static int deci(int n){
        int sum=0;
        int mult=1;

        while (n>0) {
            int rem = n%10;
            sum += rem*mult;
            mult *= 2;
            n=n/10;
        }
        
        return sum;
    }
}
