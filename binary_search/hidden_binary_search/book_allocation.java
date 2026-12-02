package binary_search.hidden_binary_search;
/*
 Book Allocation Problem
You are given number of pages in n different books and m students. The books are arranged in ascending order of number of pages. Every student is assigned to read some consecutive books. The task is to assign books in such a way that the maximum number of pages assigned to a student is minimum.


Input format

First line contains integer t as number of test cases.
Next t lines contains two lines.
For each test case, 1st line contains two integers n and m which represents the number of books and students and 2nd line contains n space separated integers which represents the number of pages of n books in ascending order.


Output format

Print the maximum number of pages that can be assigned to students.


Example 1

Input

1
4 2
12 34 67 90


Output

113


Explanation

1st students : 12 , 34, 67 (total = 113) 

2nd students : 90 (total = 90) 

Print max(113, 90)


Constraints

1 < t < 50 

1< n < 100 

1< m <= 50 

1 <= Ai <= 1000
 */

import java.util.Scanner;

public class book_allocation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();
        int y=0;

        while (y<t) {
            int nob = sc.nextInt(); // no of books
            int nos = sc.nextInt(); // no of student
            
            int[] page = new int[nob];
    
            for(int i =0 ; i<page.length;i++){
                page[i] = sc.nextInt();
            }
    
            System.out.println(min_page(page,nos));
            y++;
        }
       
    }

    

    public static int min_page(int[] page , int nos ){

        int low = 0 ;
        int high = 0 ;
        for(int i = 0 ;i<page.length ;i++){
            high = high + page[i];
        }
        int ans =0;

        while (low<=high) {
            int mid  = (low+high)/2;
            if (if_possible(page,nos,mid)) {
                ans = mid ;
                high = mid -1 ;

            }

            else{
                low = mid + 1 ;
            }
        }

        return ans;

    } 

    public static boolean if_possible(int[] page , int nos , int mid){

        int student_count = 1 ;
        int readpages = 0 ;
        
        for(int i =0 ; i<page.length;){

            if (readpages + page[i] <= mid) {
                readpages += page[i];
                i++;
            }

            else{
                student_count ++;
                readpages = 0 ;
            }

            if (student_count > nos) {
                return false;
            }
        }
            return true;
    }
}
