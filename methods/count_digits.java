package methods;

import java.util.Scanner;

public class count_digits {
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int number =sc.nextInt();
        System.out.println(count(n, number));

    }

    public static int count(int n , int number){
        int count =0;

        while (n>0) {
            int last =n%10;
            if (last==number) {
                count++;
            }
            n=n/10;
        }
        return count;
    }
}
