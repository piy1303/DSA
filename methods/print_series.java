package methods;

import java.util.Scanner;

public class print_series {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        int times= sc.nextInt();
        int multiple= sc.nextInt();
        series(times, multiple);
    }

    public static void series(int times , int multiple){

        int position =1;

        while (times>=1) {
            int t = 3 * position +2;
            // if (t<multiple) {
            //     position++;
            //     times--;
            //     continue;
            // }
            if (t%multiple!=0) {
                System.out.println(t);
                times--;
            }
            position++;
            
        }
    }
    
}
