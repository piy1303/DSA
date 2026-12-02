package methods;

import java.util.Scanner;

public class gdc_number {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int number;
        int x= sc.nextInt();
        int y= sc.nextInt();

        if (x>y) {
            number = y;
        }
        else{
            number = x;
        }
        gdc(x, y, number);
    }

    public static void gdc(int x , int y , int number){

        for(int j = number ; j>0 ; j--){
            int gdc = x%j;
            if (gdc==0) {
                gdc = y%j;
                if (gdc==0) {
                    System.out.println(j);
                    break;
                }
            }
        }
        
    }



}
