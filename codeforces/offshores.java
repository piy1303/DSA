import java.util.*;

import WEEKLY_CONTEST.concat_non_zero;

public class offshores {
    public static void main(String[] args) {
        Scanner sc =  new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            
            int n = sc.nextInt();
            int x = sc.nextInt();
            int y = sc.nextInt();

            int[] arr = new int[n];
            int sum =0;

            for (int i = 0; i < arr.length; i++) {
                arr[i] = sc.nextInt();
                sum += arr[i];
            }

            if (x == y) {
                System.out.println(0);
                continue;
            }

            if (y == 0) {
                System.out.println(sum);
                continue;
            }

            int ttc =0; //total_transfer_count
            int ttv = 0;  //total_transfer_value

            for (int i = 0; i < arr.length; i++) {

                ttc += (arr[i]/x);

                ttv += ttc * y;
            }

            int ans = Integer.MIN_VALUE;

            for (int i = 0; i < arr.length; i++) {//check kero har bank se start kernge tbh kitna paisa bachega

                int current = ( ttv + arr[i] ) - ( ( arr[i] / x) * y ) ; // abhi ke bank mein total value add ker do aur current bank ke transfer amount minus kero

                ans = Math.max(ans, current);

            }

            System.out.println(ans);


        }



    }
}
