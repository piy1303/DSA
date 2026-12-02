package codeforces;
/*
 If odd count = 0 → answer = 0.

If odd count is odd → answer = sum of all fields.

If odd count is even → answer = sum of all fields − (smallest odd field).
 */

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner( System.in);
        int t = sc.nextInt();

        int o = 0;
        while (o<t) {
            
            int n = sc.nextInt();
            long[] arr  = new long[n];

            int odd = 0;
            int even = 0; long sum=0;


            for(int i = 0 ; i<n ; i++){

                arr[i] = sc.nextLong();

                if (arr[i]%2==0) {
                    even++;
                }

                else{
                    odd++;
                }
            }

            if (odd==0) {
                System.out.println(0);
            }

            else if(odd%2 != 0 ){
                for(int k =0 ; k<n ; k ++){
                    sum += arr[k];
                }
                System.out.println(sum);
            }

            else{
                for(int k =0 ; k<n ; k ++){
                    sum += arr[k];
                }

                long min = Long.MAX_VALUE;
                
                for(int j = 0 ; j <n ; j++){

                    if (arr[j]%2 !=  0 ) {
                        min = Math.min(arr[j], min);
                    }
                }

                System.out.println(sum  - min);

            }




            o++;
        }
    }
}
