package array;
//ques ,,         araay ke sare subarray ke total sum btana only in O(n)   or           no of each element in a subarray 
public class All_subarray_sum {
    public static void main(String[] args) {
        int[] arr = {3,4,5,6};
        int n = arr.length;
        //freq*a(i)

        for (int i = 0; i < arr.length; i++) {
            arr[i] = (i+1)*(n-i)*arr[i];
        }

        int sum =0;

        for (int i = 0; i < arr.length; i++) {
            sum += arr[i]; 
        }

        System.out.println(sum);
    }    
}
