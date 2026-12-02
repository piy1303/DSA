package leetcode;

import java.util.Arrays;

/*
                                             167. Two Sum II - Input Array Is Sorted

Given a 1-indexed array of integers numbers that is already sorted in non-decreasing order, find two numbers such that they add up to a specific target number. Let these two numbers be numbers[index1] and numbers[index2] where 1 <= index1 < index2 <= numbers.length.

Return the indices of the two numbers, index1 and index2, added by one as an integer array [index1, index2] of length 2.

The tests are generated such that there is exactly one solution. You may not use the same element twice.

Your solution must use only constant extra space.

 

Example 1:

Input: numbers = [2,7,11,15], target = 9
Output: [1,2]
Explanation: The sum of 2 and 7 is 9. Therefore, index1 = 1, index2 = 2. We return [1, 2].
Example 2:

Input: numbers = [2,3,4], target = 6
Output: [1,3]
Explanation: The sum of 2 and 4 is 6. Therefore index1 = 1, index2 = 3. We return [1, 3].
Example 3:

Input: numbers = [-1,0], target = -1
Output: [1,2]
Explanation: The sum of -1 and 0 is -1. Therefore index1 = 1, index2 = 2. We return [1, 2].
 

Constraints:

2 <= numbers.length <= 3 * 104
-1000 <= numbers[i] <= 1000
numbers is sorted in non-decreasing order.
-1000 <= target <= 1000
The tests are generated such that there is exactly one solution.
 */
public class two_sum_two {
    public static void main(String[] args) {
        int[] arr ={1,2,4,11,15};
        int target =5;
        System.out.println(Arrays.toString(indexx(arr, target)));
    }
    
    public static int[] indexx(int[] arr , int target){
        int[] arr1 = new int[2];

            for(int i =0 ; i<arr.length;i++){
                int index = secondIndex(i, arr, target);
                if (index != -1) {
                    arr1[0] = i+1;
                    arr1[1] = index;
                    return arr1;
                }
                
            }
        return arr1;
    }

    public static int secondIndex(int a , int[] arr,int target){

        int low = a+1;
        int high = arr.length-1;

        while (low<=high) {
            int mid = (low+high)/2;
            int sum=isPossible(a, arr, mid , low ,high);

            if(sum==target){
                return mid+1;
            }

            else if (sum < target) {
                low = mid + 1;
            }

            else{
                high = mid + 1;
            }
        }
        return -1;
    }

    public static int isPossible(int a , int[] arr, int mid , int low , int high) {
        int length  = (high - low)+1;
        int[] arr2 = new int[length];
        int h=0;

        for(int i = low ; i<=high;i++){
            arr2[h] = arr[i];
            h++;
        }
        int sum = arr[a] + arr2[mid];
        return sum;
    }
   
   
   
        //correct code
//     public static int[] twoSum(int[] numbers, int target) {
//     int left = 0,
//     right = numbers.length - 1;

//     while (left < right) {

//         int sum = numbers[left] + numbers[right];

//         if (sum == target)
//             return new int[]{left + 1, right + 1};

//         else if (sum < target)
//             left++;
//         else
//             right--;
//     }

//     return new int[]{-1, -1}; 
// }
}
