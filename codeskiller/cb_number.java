package codeskiller;
import java.util.*;
/*
 Finding CB Numbers
Kartik Bhaiya and Kanak Bhaiya are discussing a special type of number, which they call a Coding Blocks Number (CB Number). A number qualifies as a CB Number based on the following criteria:



0 and 1 are not considered CB numbers.

The following prime numbers are always CB numbers:

2, 3, 5, 7, 11, 13, 17, 19, 23, 29.

Any other number is a CB number if it is not divisible by any of the numbers listed in point (2).
 */
public class cb_number {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        System.out.println(iscb(n));


    }

    public static boolean iscb(int n){

        int[] arr ={2,3,5,7,11,13,17,19,23,29};

        if (n==0 || n==1) {
            return false;
        }

        for(int j=0;j<10;j++){
            if (n==arr[j]) {
                return true;
            }
        }

        for(int i=0;i<10;i++){
            if (n%arr[i]==0) {
                return false;
            }
        }
        return true;
    }
}
