package Stacks_and_Queues.queues;
//linear queue
public class queue {
    
    private int[] arr;
    private int front;

    private int size ;

    public queue(){
        this(5);
    }

    public queue(int x){
        arr = new int[x];
    }

    //O(1)
    public boolean isEmpty(){
        return size==0;
    }

    //O(1)
    public boolean isFull(){
        return size==arr.length;
    }

    //O(1)
    public int size(){
        return size;
    }

    //O(1)
    public void Enqueue(int x) throws Exception{
        if (isFull()){
            throw new Exception("full ho gya ji");
        }

        int idx = front + size;
        arr[idx] = x;
        size++;
    }

    public int Dequeue() throws Exception{

        if (isEmpty()) {
            throw new Exception("koi ele nhi hai re baba");
        }
        
        int x = arr[front++];
        size--;

        return x;
        
    }    





}
