package leetcode.Hard;

import java.util.Stack;

/*
Given the head of a linked list, reverse the nodes of the list k at a time, and return the modified list.

k is a positive integer and is less than or equal to the length of the linked list. If the number of nodes is not a multiple of k then left-out nodes, in the end, should remain as it is.

You may not alter the values in the list's nodes, only nodes themselves may be changed.

 

Example 1:
Input: head = [1,2,3,4,5], k = 2
Output: [2,1,4,3,5]


Example 2:
Input: head = [1,2,3,4,5], k = 3
Output: [3,2,1,4,5]
 

Constraints:
The number of nodes in the list is n.
1 <= k <= n <= 5000
0 <= Node.val <= 1000
*/


public class leetcode25 {

    public class ListNode {
      int val;
      ListNode next;
      ListNode() {}
      ListNode(int val) { this.val = val; }
      ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }

    public static void main(String[] args) {

        int k =3;
        ListNode head = new ListNode();
        
        
        Stack<ListNode> st = new Stack<>();

        ListNode dummy = new ListNode();
        ListNode temp = dummy;
        ListNode start = head;


        while (head != null) {
            //k node add kero stack  mein
            while (head != null && st.size() < k ) {
                st.push(head);
                head = head.next;
            }

            //stack ko khali kero

            if (k == st.size()) {
             
                while (!st.isEmpty()) {
                    dummy.next = st.pop();
                    dummy = dummy.next;
                }
            }

            else{
                dummy.next = start;
            }

            start = head;

        }

        
            dummy.next = null;
            return temp.next;
        
        

    }

}