package methods;

import java.util.Scanner;

public class any_to_any_conservertion {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int src = sc.nextInt();
        int des = sc.nextInt();
        int numb = sc.nextInt();
        System.out.println(convert(src, numb));
    }
    public static int deci(int src,int des,int numb){
        int sorc = convert(src, numb);
        int sum=0;
        int mult=1;
       
        while (numb>0) {
            int rem = numb%des;
            sum += rem*mult;
            mult *= sorc;
            numb=numb/des;
        }
        return sum;
    }

    public static int convert(int src , int numb){
        int sum =0;
        int co =0;
        while (numb>0) {
            int last =numb%10;
            sum += last * Math.pow(src, co);
            numb /= 10;
            co++;
        }
        return sum;
    }
}
