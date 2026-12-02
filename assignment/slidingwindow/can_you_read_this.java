package assignment.slidingwindow;
/*
One of the important aspect of object oriented programming is readability of the code. To enhance the readability of code, developers write 
function and variable names in Camel Case. You are given a string, S, written in Camel Case. FindAllTheWordsContainedInIt.


Input Format
A single line contains the string.


Constraints
|S|<=1000


Output Format
Print words present in the string, in the order in which it appears in the string.


Sample Input
IAmACompetitiveProgrammer
Sample Output
I
Am
A
Competitive
Programmer
Explanation
There are 5 words in the string.
*/
public class can_you_read_this {
    public static void main(String[] args) {
        String s = "LoveCoding";
    }

    public static String line(String s){

        int start =0;
        int end = 0;

        while (end<s.length()) {
            if (s.charAt(end) >= 65 && s.charAt(end) <= 90) {

                start = end + 1;

                while (start < s.length() && s.charAt(start) >= 97 && s.charAt(start) <= 122) {
                    start++;
                }

                System.out.println(s.substring(end, start));

                end = start;

            }

            else{
                end++;
            }
        }


    }
}
