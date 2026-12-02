package Stacks_and_Queues.stacks;

public class stack {

    private int[] arr;
    
    private int idx = -1;

    public stack(){
       this(5);
    }

    public stack(int n){
        arr = new int[n];
    }

    public boolean isEmpty(){
        return idx == -1;
    }

    public boolean isfull(){
        return size() == arr.length;
    }

    public void push(int x) throws Exception{
        if (isfull()) {
            throw new Exception("bklol tera stack kb ka full ho gya hai element ko add mt kerna");
        }
        arr[++idx] = x ;
    }

    public int pop(int x) throws Exception{
        if (isEmpty()) {
            throw new Exception("kuch nhi hai tere stack mein");
        }
        return arr[idx--];
    }

    public int size(){
        return idx+1;
    }

    public int peek(){
        return arr[idx];
    }

    public void Display(){
        for(int i =0 ; i <= idx ; i++){
            System.out.println(arr[i] +" ");
        }
        System.out.println();
    }

}
