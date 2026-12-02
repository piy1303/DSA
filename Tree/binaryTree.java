import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class binaryTree {

    private class Node{
        int val;
        Node left;
        Node right;

        public Node(int val){
            this.val=val;
        }

    }

    private Node root;

    Scanner sc = new Scanner(System.in);

    public binaryTree(){
        root = CreateTree();
    }


    private Node CreateTree(){
        int val = sc.nextInt();
        Node nn = new Node(val);

        boolean hlc = sc.nextBoolean();
        if (hlc) {
            nn.left = CreateTree();
        }

        boolean hrc = sc.nextBoolean();
        if (hrc) {
            nn.right = CreateTree();
        }

        return nn;
    }

    public void display(){
        Display(root);
    }

    private void Display(Node nn){

        if (root == null) {
            return;
        }

        String s = " <-- " + nn.val + " -->";

        if (nn.left != null) {
            s = nn.left.val + s;
        }

        else{
            s = "." + s;
        }


        if(nn.right != null){
            s = s+nn.right.val;
        }

        else{
            s = s+".";
        }

        System.out.println(s);
        Display(nn.left);
        Display(nn.right);
    }


    public int max(){
        return max(root);
    }
                                                                // BASICS OF TREE QUESTIONS


    private int max(Node node){

        if (node == null) {
            return Integer.MIN_VALUE;
        }

        int left = max(node.left);

        int right = max(node.right);

        return Math.max( node.val, Math.max(left, right));
    }


    private boolean find(Node node , int target){
        
        if (node == null) {
            return false;
        }

        if (node.val == target) {
            return true;
        }
        
        
        boolean left = find(node.left, target);
        boolean right = find(node.right, target);

        return left || right;


        
    }

    public int height(){
        return height(root);
    }

    public int height(Node node){

        if (node == null) {
            return -1;
        }

        int left = height(node.left);
        
        int right = height(node.right);

        return Math.max(left, right)+1;

    }


                                                                    // TREE TRAVERSAL
                                                            
    
       // 1) pre-order

       public void preOrder(){
            preOrder(root);
            System.out.println();
       }

    private void preOrder(Node node){

        if (node == null) {
            return ;
        }

        System.out.print(node.val+" ");

        preOrder(node.left);
        preOrder(node.right);

    }



    // 2) IN-order

       public void InOrder(){
            InOrder(root);
            System.out.println();
       }

    private void InOrder(Node node){

        if (node == null) {
            return ;
        }

        InOrder(node.left);

        System.out.print(node.val+" ");

        InOrder(node.right);

    }


    // 3) Post-order

       public void PostOrder(){
            PostOrder(root);
            System.out.println();
       }

    private void PostOrder(Node node){

        if (node == null) {
            return ;
        }

        PostOrder(node.left);
        PostOrder(node.right);

        System.out.print(node.val+" ");

    }



    // 4) level-order

    public void LevelOrder(){
            
        Queue<Node> q = new LinkedList<>();

            q.add(root);

            while (!q.isEmpty()){
                Node r=q.poll();

                System.out.println(r.val+" ");
                
                if (r.left!=null){
                    q.add(r.left);
                }
                
                if(r.right!=null){
                    q.add(r.right);
                }

            }

        System.out.println();
    } 


    

}