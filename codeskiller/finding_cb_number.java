package codeskiller;

import java.util.Scanner;

/*
                                                            Finding CB Numbers


Kartik Bhaiya and Kanak Bhaiya are discussing a special type of number, which they call a Coding Blocks Number (CB Number). A number qualifies as a CB Number based on the following criteria:



0 and 1 are not considered CB numbers.

The following prime numbers are always CB numbers:

2, 3, 5, 7, 11, 13, 17, 19, 23, 29.

Any other number is a CB number if it is not divisible by any of the numbers listed in point (2).



The Challenge

Kartik Bhaiya challenges Kanak Bhaiya with a problem:

He provides a string of digits, and Kanak Bhaiya must determine the maximum number of CB numbers that can be extracted from it while following these constraints:


1. Non-overlapping Substrings:


A CB number cannot be a substring or superstring of another chosen CB number.

Example: In 4991, both 499 and 991 are CB numbers, but we can choose only one of them.


2. Valid Substring Selection:


The CB number must be a contiguous substring of the given string.

Example: In 481, we cannot select 41 as a CB number because 41 is not a contiguous substring of "481."


3. Maximization Goal:


Since multiple solutions may exist, the goal is to find the maximum number of CB numbers that can be extracted from the given string.


Kanak Bhaiya has a class of Launchpad students to teach and needs help solving this challenge. Assist him in finding the solution.


Input format

First line contain size of the string.


Next line is A string of digits.


Output format

Maximum number of CB numbers that can be formed.


Example 1

Input
5
81615

Output
2

Explanation:
For the string "81615"

Digits	Possible Substrings
1-digit	8, 1, 6, 1, 5
2-digit	81, 16, 61, 15
3-digit	816, 161, 615
4-digit	8161, 1615
5-digit	81615


Constraints

1 <= Length of strings of digits <= 17
 */
public class finding_cb_number {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        lengthwise_substring(s);

    }

      public static  void lengthwise_substring(String s){

        int c=0;
        boolean[] visited = new boolean[s.length()];

        for(int length = 1; length<=s.length();length++){
           
            for(int j = length ; j<=s.length();j++){
                 int i = j - length;
                long num = Long.parseLong(s.substring(i,j));
                if (iscb(num) && isVisited(visited, i, j-1)) {
                    c++;
                    for(int k=i;k<=j-1;k++){
                        visited[k]=true;
                    }
                }
            }           
        }
        System.out.println(c);

    }

    public static boolean isVisited(boolean[] visited , int start ,int end) {
        for(int k =start ; k<=end ; k++){
            if (visited[k] == true) {
                return false;
            }
        }
        return true;
    }
     public static boolean iscb(long n){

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
