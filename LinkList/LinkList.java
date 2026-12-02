package LinkList;

import methods.prime;

/*LinkList_Class */
public class LinkList {

    private class Node {
        int val;
        Node next;

        public Node(int val){
            this.val=val;
        }
    }

    private Node head;
    private Node tail;
    private int size;

    public void addfirst(int item) {

        Node nn = new Node(item);

        if (size == 0) {
            head = nn;
            tail = nn;
            size++;
        }

        else{
            nn.next=head;
            head=nn;
            size++;
        }
    }


    public void addlast(int item){
        if (size == 0) {
            addfirst(item);
        }

        else{
            Node nn = new Node(item);
            tail.next = nn;
            tail = nn;
            size ++;
        }
    }


    private Node getNode(int k){
        Node temp = head;
        for (int i = 0; i < k; i++) {
            temp = temp.next;
        }
        return temp;
    }

    public void add_at_index(int item , int k){
        if (k==0) {
            addfirst(item);
        }

        else if (k == size -1) {
            addlast(item);
        }

        else{
            Node nn = new Node(item);
            Node prev = getNode(k-1);
            nn.next = prev.next;
            prev.next = nn;
            size++;
        }
    }

    public int getfirst(){
        return head.val;
    }
    
    public int getlast(){
        return tail.val;
    }

    public int getatindex(int k){
        return getNode(k).val;
    }

    public int removefirst(){
        Node temp = head;

        if (size ==1) {
            head = null;
            tail = null;
            size = 0;
        }

        else{
            head = head.next;
            temp.next = null;
            size--;
        }

        return temp.val;
    }

    public int removelast(){

        int val = tail.val;

        if (size == 1) {
            removefirst();
        }

        else{
            Node prev = getNode(size-2);
            prev.next=null;
            tail=prev;
            size--;
        }

        return val;
    }

    public int removeatindex(int k){

        int val = tail.val;

        if (k==0) {
            return removefirst();
        }

        else if(k == size -1) return removelast();


        else{
            Node prev = getNode(k-1);
            Node curr = prev.next;
            prev.next = curr.next;
            curr.next=null;
            size--;
            return curr.val;
        }

    }

    public void display(){
        Node temp = head;
        while (temp != null) {
            System.out.println(temp.val + "->");
            temp = temp.next;
        }
        System.out.println();
    }

    
}
