package assignment;
/*
 Due to an immense rise in Pollution, Kejriwal is back with the Odd and Even Rule in Delhi. The scheme is as follows, each car will be allowed to run on Sunday if the sum of digits which are even is divisible by 4 or sum of digits which are odd in that number is divisible by 3. However to check every car for the above criteria can't be done by the Delhi Police. You need to help Delhi Police by finding out if a car numbered N will be allowed to run on Sunday?


Input Format
The first line contains N , then N integers follow each denoting the number of the car.


Constraints
N<=1000 Car No >=0 && Car No <=1000000000


Output Format
N lines each denoting "Yes" or "No" depending upon whether that car will be allowed on Sunday or Not !


Sample Input
2
12345
12134
Sample Output
Yes
No
Explanation
1 + 3 + 5 = 9 which is divisible by 3
1 + 1 + 3 = 5 which is NOT divisible by 3 and 2+4 = 6 which is not divisble by 4.
 */

import java.util.Scanner;

public class odd_even_car {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        int n =sc.nextInt();
        check(n);

    }
    public static void check(int n){

        while (n>0) {
            int car_no = sc.nextInt();
            int even =0; int odd=0;

        while (car_no>0) {
            int last_digit = car_no%10;

            if (last_digit%2==0) {
                even += last_digit;
            }
            else{
                odd += last_digit;
            }

            car_no /= 10;

        }
       
        if (even%4==0 || odd%3==0) {
            System.out.println ("Yes");
        }
        else{
            System.out.println("No");
        }
            n--;
        }
        
    }

}
