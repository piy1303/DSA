import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.TreeMap;

class TOP_View {

    public class TreeNode {
		int val;
		TreeNode left;
		TreeNode right;

		TreeNode() {
		}

		TreeNode(int val) {
			this.val = val;
		}

		TreeNode(int val, TreeNode left, TreeNode right) {
			this.val = val;
			this.left = left;
			this.right = right;
            
		}
	}

	class Solution {
		public List<Integer> TopView(TreeNode root) {

            Queue<pair> q = new LinkedList<>();
            TreeMap<Integer,Integer> map = new TreeMap<>();
        
            q.add(new pair(root, 0));

            while (!q.isEmpty()) {
                
                pair rp = q.poll();
                if (!map.containsKey(rp.vt)) {
                    map.put(rp.vt, rp.node.val);
                }

                if (rp.node.left != null) {
                    q.add(new pair(rp.node.left, rp.vt-1));
                }

                if (rp.node.right != null) {
                    q.add(new pair(rp.node.right, rp.vt+1));
                }
                

            }

            List<Integer> ll = new ArrayList<>();
            for (int k : map.keySet()) {
                ll.add(map.get(k));
            }

            return ll;

        }


        
	}

    class pair{
        TreeNode node;
        int vt;

        public pair(TreeNode node , int vt){
            this.node = node;
            this.vt = vt;
        }
    }

}