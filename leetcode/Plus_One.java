package leetcode;
/*
                                                                66. Plus One
Easy
Topics
premium lock icon
Companies
You are given a large integer represented as an integer array digits, where each digits[i] is the ith digit of the integer. The digits are ordered from most significant to least significant in left-to-right order. The large integer does not contain any leading 0's.

Increment the large integer by one and return the resulting array of digits.

 

Example 1:

Input: digits = [1,2,3]
Output: [1,2,4]
Explanation: The array represents the integer 123.
Incrementing by one gives 123 + 1 = 124.
Thus, the result should be [1,2,4].
Example 2:

Input: digits = [4,3,2,1]
Output: [4,3,2,2]
Explanation: The array represents the integer 4321.
Incrementing by one gives 4321 + 1 = 4322.
Thus, the result should be [4,3,2,2].
Example 3:

Input: digits = [9]
Output: [1,0]
Explanation: The array represents the integer 9.
Incrementing by one gives 9 + 1 = 10.
Thus, the result should be [1,0].
 

Constraints:

1 <= digits.length <= 100
0 <= digits[i] <= 9
digits does not contain any leading 0's.
 */
public class Plus_One {
    public static void main(String[] args) {
        int[] arr = {4,3,2,1};

        Plus(arr);
        


    }

    public static int[] Plus(int[] arr){

        
        if (arr[ arr.length - 1] < 9 ) {
            arr[arr.length-1] = arr[arr.length-1] +1 ;
            return arr;
        }

        else{

           int count =0;
           for (int x =0; x<arr.length;x++){
                if (arr[x] == 9) {
                    count += 1;
                }
            }

            if(count == arr.length ){
                int[] arr1 = new int[arr.length+1];
                arr1[0] = 1;

                return arr1;
            }


            else {
                long sum = 0;

                for(int j = 0; j<arr.length;j++){
                    sum = sum *10 + arr[j];
                }

                long total = sum + 1 ;

                for(int k = arr.length - 1 ; k >=0; k--){
                    long last = total % 10 ;
                    arr[k] = (int)last ;
                    total /= 10; 
                }

                return arr;

            }

        }

       

    }
}

 