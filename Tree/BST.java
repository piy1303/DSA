
public class BST {

    class Node{
        int val;
        Node left;
        Node right;

        public Node(int val){
            this.val=val;
        }
    }

    private Node root;

    public BST(int[] in){
        root = createTree(in,0,in.length-1);
    }

    private Node createTree(int[] in , int si,int ei){

        if (si>ei) {
            
            return null;
        }

        int mid = (si+ei)/2;

        Node node = new Node(in[mid]);

        node.left = createTree(in, si, mid-1);
        node.right = createTree(in, mid+1, ei);

        return node;

    }


}