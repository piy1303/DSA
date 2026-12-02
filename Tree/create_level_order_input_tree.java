import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

import org.w3c.dom.Node;

public class create_level_order_input_tree {
    
    class Node{
        int val;
        Node left;
        Node right;

        public Node(int val){
            this.val=val;
        }
    }


    private Node root;

    public create_level_order_input_tree(){
        CreateTree();
    }

    private void CreateTree(){
        
        Scanner sc = new Scanner(System.in);

        int item = sc.nextInt();
        Node nn = new Node(item);
        root = nn;

        Queue<Node> q = new LinkedList<>();

        q.add(nn);

        while (!q.isEmpty()) {
            
            Node r = q.poll();

            int c1 = sc.nextInt();
            int c2 = sc.nextInt();

            if (c1 != -1) {
                
                Node n = new Node(c1);
                r.left=n;
                q.add(n);
            }

            if (c2 != -1) {
                Node n = new Node(c2);
                r.right=n;
                q.add(n);
            }

        }

        

    }
}
