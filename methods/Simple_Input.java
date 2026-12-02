package methods;
/*
 Given a list of numbers, stop processing input after the cumulative sum of all the input becomes negative.


Input Format
A list of integers to be processed


Constraints
All numbers input are integers between -1000 and 1000.


Output Format
Print all the numbers before the cumulative sum become negative.


Sample Input
1
2
88
-100
49
Sample Output
1
2
88
 */

import java.util.Scanner;

public class Simple_Input {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        int list;
        int sum =0;
        do{
             list = sc.nextInt();
             sum += list;
            if (sum<0) {
                break;
            }
            else{
                System.out.println(list);
            }
            
        }
        while (sum>=0) ;
            
        
    }
}
