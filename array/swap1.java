package array;
// question will it swap?
public class swap1 {
    public static void main(String[] args) {
        // int[] arr = new int[]{10,20,30,40,50};                    one of wriiting 
        int[] arr = {10,20,30,40,50};
        System.out.println(arr[0] + " " + arr[1]);
        Swap(arr[0],arr[1]);
        System.out.println(arr[0] + " " + arr[1]);
    }
    public static void Swap(int a , int b){
        int temp =a;
        a=b;
        b=temp;
    }
}
