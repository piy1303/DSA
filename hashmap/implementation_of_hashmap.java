import org.w3c.dom.Node;

public class implementation_of_hashmap<K , V> {
    
    class node<K , V> {
        K key;
        V value;
        Node next;

        public void Node(K key , V value){
            this.key=key;
            this.value=value;
        }

    }



    private  int size;

    private  Node[] arr;

    public implementation_of_hashmap(){
        this(4);
    }
    

    
    public implementation_of_hashmap(int n){
        arr = new Node[n];
    }



    public  void put(K key , V value){

        int idx =hashfun(key);
        Node temp = arr[idx];

        while (temp != null) {

            if (temp.key.equals(key)) {
            
                temp.value=value;
            
                return ;
            
            }

            temp = temp.next;
        }

        temp = arr[idx];
        Node nn = new Node<>(key,value);
        nn.next=temp;
        size++;
        arr[idx] = nn;

        double thf = 2.0;
        double lfa =(1.0*size)/arr.length;

        if (lfa >thf) {
            rehasing();
        }

    }

    
    private void rehasing() {
        
        Node[] new_arr = new Node[2*size];

        Node[] old_arr = arr;

        arr = new_arr;
        size=0;
        
        for (Node n : old_arr) {
           
            while (n != null) {
           
                put((K)(n.key) , (V)(n.value));
           
                n=n.next;
          
            }
        
        
        }
        
    }



    public  V get(K key){

        int idx =hashfun(key);
        Node temp = arr[idx];

        while (temp != null) {

            if (temp.key.equals(key)) {
        
                return (V) temp.value;
            
            }

            temp = temp.next;
        }

        return null;

    }


    public boolean containsKey(K key){

        int idx =hashfun(key);
        Node temp = arr[idx];

        while (temp != null) {

            if (temp.key.equals(key)) {
        
                return true;
            
            }

            temp = temp.next;
        }

        return false;
    }

    
    public int hashfun(K key){

        int idx = key.hashCode()%arr.length;

        if (idx < 0) {
            idx += arr.length;
        }

        return  idx;
    }

     
    public V remove(K key){
        int idx = hashfun(key);
        Node curr = arr[idx];
        Node prev = null;

        while (curr != null) {
            
            if (curr.key.equals(key)) {
                break;
            }

            prev = curr;
            curr = curr.next;
        }

        if (curr == null) {
            return null;
        }

        else if (prev == null) {
            arr[idx]=curr.next;
        }

        else{
            prev.next=curr.next;
        }

        curr.next = null;
        size--;

        return (V) curr.value;

    }

    public  String toString(){
        String s ="{";
        for (Node node : arr) {
            while (n != null) {
                s = s + n.key + "=" + n.value + ",";
                n=n.next;
            }
        }

        return  s = s+"}";
    }




}
