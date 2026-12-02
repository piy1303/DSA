package hackerblock.assignment8;

import java.util.Scanner;

/*Take as input str, a number in form of a string. Write a recursive function to convert the number in string form to number in integer form. E.g. for “1234” return 1234. Print the value returned.


Input Format
Enter a number in form of a String


Constraints
1 <= Length of String <= 10


Output Format
Print the number after converting it into integer


Sample Input
1234
Sample Output
1234
Explanation
Convert the string to int. Do not use any inbuilt functions. */
public class str_to_int {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        String s = sc.nextLine();

        System.out.println(convert(s, 0, 0));

    }

    public static int convert(String s , int idx , int ans){

        if (idx >= s.length()) {
            return ans;
        }

        return convert(s, idx+1, ans*10 + s.charAt(idx) - '0');
    }

}
