import javax.swing.tree.TreeNode;

import org.w3c.dom.Node;

import recursion.one_work_rescursion.max;

public class Delete_Node_in_BST {

    public TreeNode delete(TreeNode root , int val){

        if (root == null) {
            return null;
        }

        if (root.val < val) {
            root.right = delete(root.right , val);
        }

        else if (root.val > val) {
            root.left = delete(root.left, val);
        }

        else{

            if (root.left == null) {
                return root.right;
            }

            else if (root.right == null) {
                return root.left;
            }

            else{
                int max = max(root.left);
                root.left = delete(root.left, max);
                root.val = max;
            }
            
        }

        return root;
    }

    public int max(TreeNode root){

        if (root == null) {
            return Integer.MIN_VALUE;
        }

        int rmax = max(root.right);

        return Math.max(rmax , root.val);
    }
}
