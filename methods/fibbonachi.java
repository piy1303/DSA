package methods;

import java.util.Scanner;

public class fibbonachi {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n= sc.nextInt();
        fibbo(n);
        }

    public static void fibbo(int n){

        int number=1;
        int a = 1;
        int b =0;
        int temp=0;
        while (number<=n) {
            temp += a ;
            a=b;
            b=temp;
            number++;
    }
    System.out.println(temp);
    }


}